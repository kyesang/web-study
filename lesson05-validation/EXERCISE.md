# 5강 문제

## 문제 1. 검증 규칙
[SignupRequest](src/main/java/com/study/lesson05/SignupRequest.java) 에 어노테이션을 붙이세요.
- `name`: 공백 불가
- `email`: 공백 불가 + 이메일 형식
- `age`: 14 이상

## 문제 2. 검증 켜기
[UserController](src/main/java/com/study/lesson05/UserController.java) 의 `signup` 파라미터에 `@Valid` 를 붙이세요. (TODO 1)

## 문제 3. 전역 예외 처리기
[GlobalExceptionHandler](src/main/java/com/study/lesson05/GlobalExceptionHandler.java) 를 완성하세요.

| 예외 | 상태 | 응답 본문 |
|------|------|-----------|
| `MethodArgumentNotValidException` | 400 | `{"errors":{"필드":"메시지", ...}}` |
| `NotFoundException` | 404 | `{"message":"예외 메시지"}` |

```bash
./gradlew :lesson05-validation:test
```

## 도전 문제 (테스트 없음)
- 검증 메시지를 한국어로 바꿔 보세요. `@NotBlank(message = "이름은 필수입니다")`
- `@Size(min = 2, max = 10)` 를 `name` 에 추가해 보세요.
- `GET /users/{id}` 의 `{id}` 에 `abc` 를 넣으면 어떤 응답이 올까요? `MethodArgumentTypeMismatchException` 을 400 으로 처리하는 핸들러를 추가해 보세요.
- 처리하지 못한 `Exception` 전체를 500 + `{"message":"Internal error"}` 로 감싸는 핸들러도 만들어 보세요. 왜 상세 메시지를 노출하면 안 될까요?

---

## 🌱 Git 연습: 작업 임시 보관 (stash)
상황: 5강을 풀고 있는데 갑자기 **3강 코드의 버그를 고쳐 달라**는 요청이 왔습니다. 하지만 지금 작업은 미완성이라 커밋하기 싫습니다.

```bash
git switch main && git pull
git switch -c lesson05-validation

# 문제를 반쯤 풀다가 ...
git status                       # 수정된 파일이 있는 상태
git stash push -m "5강 작업 중"   # 작업 내용을 서랍에 넣고 깨끗한 상태로

git switch main
git switch -c fix/lesson03-divide
# lesson03 의 CalcController 주석 오타 같은 걸 하나 고치고 커밋
git commit -am "fix(lesson03): 주석 오타 수정"
git push -u origin fix/lesson03-divide
gh pr create --fill && gh pr merge --merge --delete-branch

git switch lesson05-validation
git stash list                   # 서랍에 뭐가 있나
git stash pop                    # 꺼내서 작업 이어가기
```
> `git commit -am` 은 이미 추적 중인 파일만 add+commit 합니다. (새 파일은 포함되지 않아요)

이후 5강을 마무리하고 PR → 머지. 참고로 `fix/lesson03-divide` 가 머지된 main 을 5강 브랜치에 가져오고 싶다면 `git merge main` 을 해 보세요.

**체크리스트**
- [ ] `git stash list` 에서 보관한 항목을 확인했고 `pop` 으로 복원했다
- [ ] stash 가 필요한 상황을 설명할 수 있다 (브랜치를 옮겨야 하는데 커밋하기엔 이른 경우)
