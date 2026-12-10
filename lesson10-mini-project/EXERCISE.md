# 10강 문제

## 문제 1. 인수 테스트 통과시키기
[README.md](README.md) 의 명세대로 Todo API 를 구현해 12개 테스트를 모두 통과시키세요.
처음에는 `src/main/java/com/study/lesson10/` 에 `Lesson10Application` 하나만 있습니다.

```bash
./gradlew :lesson10-mini-project:test
```

## 문제 2. 직접 써 보기
`bootRun` 후 `curl` 로 시나리오를 따라 해 보세요.
```bash
curl -i -X POST localhost:8080/api/todos -H 'Content-Type: application/json' -d '{"title":"Git 공부","description":"PR 올리기"}'
curl -i -X POST localhost:8080/api/todos -H 'Content-Type: application/json' -d '{"title":"Git 공부","description":"중복"}'   # 409
curl -i -X POST localhost:8080/api/todos -H 'Content-Type: application/json' -d '{"title":"","description":"x"}'            # 400
curl "localhost:8080/api/todos?page=0&size=5"
curl -i -X PATCH localhost:8080/api/todos/1/done
curl "localhost:8080/api/todos?done=true"
```

## 문제 3. 스스로 확장 (자유 과제, 테스트는 직접 작성)
하나 이상 골라서 **테스트를 먼저 쓰고** 구현해 보세요.
- [ ] 제목 검색: `GET /api/todos?keyword=git` (제목에 포함)
- [ ] 마감일(`dueDate`) 필드 추가, 마감일 순 정렬
- [ ] 우선순위(`enum Priority { LOW, MEDIUM, HIGH }`) 추가
- [ ] `@Profile("dev")` 일 때 시작 시 샘플 데이터 3건 입력 (`CommandLineRunner`)
- [ ] 서비스 단위 테스트를 Mockito 로 작성 (`@ExtendWith(MockitoExtension.class)`)
- [ ] 운영용 프로파일 `application-prod.properties` 를 만들고 `ddl-auto=validate` + `show-sql=false`

---

## 🌱 Git 연습: 태그와 릴리스, 이슈 연결
마지막 레슨이니 저장소를 마무리하고 **릴리스**까지 해 봅니다.

### 1) 이슈 → 브랜치 → PR → 이슈 자동 닫기
```bash
gh issue create --title "Todo 제목 검색 기능 추가" --body "GET /api/todos?keyword= 지원"
# 출력된 이슈 번호가 #1 이라면
git switch main && git pull
git switch -c feature/todo-search
# ... 구현, 커밋 ...
git push -u origin feature/todo-search
gh pr create --title "Todo 제목 검색" --body "Closes #1"      # 'Closes #번호' 를 쓰면 머지 시 이슈가 자동으로 닫힘
gh pr merge --merge --delete-branch
```

### 2) 미니 프로젝트 마무리 PR
```bash
git switch -c lesson10-mini-project
git add lesson10-mini-project
git commit -m "feat(lesson10): Todo 관리 API 구현"
git push -u origin lesson10-mini-project
gh pr create --fill && gh pr merge --merge --delete-branch
git switch main && git pull
```

### 3) 태그와 릴리스
```bash
git tag -a v1.0.0 -m "Spring Boot 10강 완료"
git push origin v1.0.0
gh release create v1.0.0 --title "v1.0.0 — 10강 완료" --notes "1~10강 예제 완료. 모든 테스트 통과."
git tag                          # 태그 목록
```

### 4) README 정리
- 루트 [README.md](../README.md) 맨 위에 "완료한 강 체크리스트" 를 추가하고 직접 소감을 한 줄씩 적어 보세요. (docs 커밋)
- 저장소 소개글(About)과 토픽을 설정: `gh repo edit --description "Spring Boot 10강 학습" --add-topic spring-boot`

**최종 체크리스트**
- [ ] `git log --oneline --graph --all` 에서 10주 동안의 브랜치/머지 흐름이 보인다
- [ ] PR 에 `Closes #N` 을 써서 이슈가 자동으로 닫히는 것을 확인했다
- [ ] 태그 `v1.0.0` 과 GitHub Release 가 만들어졌다
- [ ] 지금 `git status` 가 깨끗하다
