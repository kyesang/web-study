# 9강 문제

도서(Book) API 를 계층 구조로 완성합니다. 엔티티/Repository/DTO/예외 처리기는 준비되어 있고, **Service 와 Controller** 가 TODO 입니다.

## 문제 1. BookService
[BookService](src/main/java/com/study/lesson09/BookService.java) 의 TODO 1~6 을 구현하세요.
- `create`: 음수 가격은 `IllegalArgumentException("price must be >= 0")`
- `findAll`/`findById`: 읽기 전용 트랜잭션. 없으면 `BookNotFoundException`
- `update`: **`save()` 호출 없이** 변경 감지로 반영
- `delete`
- `createAll`: 하나라도 실패하면 전부 롤백

```bash
./gradlew :lesson09-layered:test --tests '*BookServiceTest'
```

## 문제 2. BookController
[BookController](src/main/java/com/study/lesson09/BookController.java) 에 REST 엔드포인트를 구현하세요. 서비스에 위임만 합니다.

```bash
./gradlew :lesson09-layered:test --tests '*BookApiTest'
```

## 문제 3. 롤백 직접 확인
1. `createAll` 에서 `@Transactional` 을 지우고 `createAll_하나라도_실패하면_전부_롤백` 테스트를 돌려 보세요. 왜 실패하나요? (첫 번째 책이 이미 커밋되어 버림)
2. 다시 붙이면 통과합니다. 이게 트랜잭션입니다.

## 도전 문제 (테스트 없음)
- `GET /books?author=김` 으로 저자 검색 (8강의 쿼리 메서드 `findByAuthor` 활용)
- 5강의 검증을 적용: `BookRequest` 에 `@NotBlank title`, `@PositiveOrZero price` 를 붙이고 `@Valid` 로 400 처리. (그러면 `price must be >= 0` 서비스 검사와 역할이 겹치는데, 어느 쪽이 맞을지 생각해 보세요.)
- `GET /books` 를 8강의 `Pageable` 로 페이징해 보세요.

---

## 🌱 Git 연습: 커밋 정리 (`rebase -i`, `reflog`)
작업하며 만든 지저분한 커밋을 PR 전에 깔끔하게 정리해 봅니다. (**push 하기 전 내 브랜치에서만!**)

```bash
git switch main && git pull
git switch -c lesson09-layered

# 일부러 잘게 쪼개진 커밋을 여러 개 만든다
git commit --allow-empty -m "wip: service 시작"
git commit --allow-empty -m "wip: 오타 수정"
git commit --allow-empty -m "wip: controller"
git add lesson09-layered && git commit -m "feat(lesson09): 도서 API 계층 구현"
git log --oneline
```

**squash 로 합치기**
```bash
git rebase -i HEAD~4
```
에디터에서 첫 줄은 `pick` 그대로 두고, 나머지 줄의 `pick` 을 `squash`(또는 `s`) 로 바꾸고 저장 → 합쳐진 커밋 메시지를 정리해 저장합니다.
```
pick   1111111 wip: service 시작
squash 2222222 wip: 오타 수정
squash 3333333 wip: controller
squash 4444444 feat(lesson09): 도서 API 계층 구현
```
```bash
git log --oneline          # 커밋이 1개로 합쳐졌다
```

**실수했을 때 되돌리는 안전망: reflog**
```bash
git reflog                 # HEAD 가 이동한 모든 기록 (rebase 이전 위치도 남아 있음)
git reset --hard HEAD@{N}  # 해당 시점으로 복구 (N 은 reflog 번호) ⚠️ 작업 폴더 변경도 덮어씀
```
마지막으로 push → PR → 머지. 머지 방식도 GitHub PR 화면의 "Squash and merge" 로 해 보세요. (`gh pr merge --squash --delete-branch`)

**체크리스트**
- [ ] `rebase -i` 에서 `pick`/`squash`/`reword` 의 의미를 안다
- [ ] 이미 push 한 커밋은 rebase 하면 안 되는 이유를 설명할 수 있다
- [ ] `git reflog` 로 이전 상태를 찾아 복구해 봤다
