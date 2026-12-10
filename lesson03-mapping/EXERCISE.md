# 3강 문제

[CalcController](src/main/java/com/study/lesson03/CalcController.java) 위의 주석에 5개의 TODO 가 있습니다. 클래스에 `@RequestMapping("/calc")` 를 붙여 공통 경로를 처리해 보세요.

| # | 요청 | 응답 |
|---|------|------|
| 1 | `GET /calc/add?a=1&b=2` | `3` |
| 2 | `GET /calc/power?base=2&exp=3` | `8` (exp 생략 시 2제곱) |
| 3 | `POST /calc/multiply` `{"a":3,"b":4}` | `{"result":12}` |
| 4 | `GET /calc/divide?a=10&b=2` | `{"result":5}`, b=0 이면 **400** |
| 5 | `GET /calc/hello` + 헤더 `X-Name: Kim` | `Hi, Kim` |

```bash
./gradlew :lesson03-mapping:test
```

## 도전 문제 (테스트 없음)
- `GET /calc/add` 에서 `a` 를 빼먹고 호출하면 어떤 상태 코드가 나오나요? `curl -i` 로 확인해 보세요.
- `GET /calc/sum?numbers=1,2,3,4` 처럼 콤마로 구분된 값을 `List<Integer>` 로 받아 합계를 구해 보세요.
- `GET /calc/echo` 를 만들어 요청 헤더 `User-Agent` 를 그대로 돌려주세요. (`@RequestHeader`)

---

## 🌱 Git 연습: Pull Request 로 병합
이번 레슨부터는 직접 merge 하는 대신 **PR(Pull Request)** 을 거칩니다. 실무 협업의 기본 흐름이에요.

```bash
git switch main && git pull
git switch -c lesson03-mapping

# ... 문제 풀기, 테스트 통과 확인 ...

git add lesson03-mapping
git commit -m "feat(lesson03): 계산기 API 구현"
git push -u origin lesson03-mapping

gh pr create --title "3강: 요청 매핑 계산기 API" --body "add/power/multiply/divide/hello 구현. 테스트 통과."
gh pr view --web                      # 브라우저에서 PR 화면 보기. Files changed 탭을 살펴보세요.
gh pr merge --merge --delete-branch   # 머지 (원격 브랜치도 삭제)
git switch main && git pull           # 로컬 main 최신화
git branch -d lesson03-mapping        # 로컬 브랜치 삭제
```

**체크리스트**
- [ ] GitHub 의 PR 화면에서 내가 바꾼 파일 목록과 diff 를 봤다
- [ ] 머지 후 `git log --oneline --graph` 에서 merge 커밋이 보인다
