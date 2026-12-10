# 10강. 미니 프로젝트 — Todo 관리 API

1~9강에서 배운 것을 모두 써서 **설계부터 직접** 만들어 봅니다. 이번에는 뼈대가 없습니다. 어떤 클래스를 만들지 스스로 정합니다.
대신 요구사항(아래)을 지키는지 검증하는 **인수 테스트**([TodoApiTest](src/test/java/com/study/lesson10/TodoApiTest.java))가 준비되어 있습니다.

## 쓰게 되는 기술 (복습 지도)
| 강 | 사용처 |
|----|--------|
| 1, 3 | 컨트롤러, 요청 매핑, `ResponseEntity` |
| 2 | 계층별 빈, 생성자 주입 |
| 5 | `@Valid` 검증, `@RestControllerAdvice` |
| 6 | REST 설계, 상태 코드 |
| 7, 8 | 엔티티, `JpaRepository`, 쿼리 메서드, 페이징 |
| 9 | Controller–Service–Repository, DTO, `@Transactional` |

## 요구사항 (API 명세)

기본 경로 `/api/todos`. 에러 응답은 아래 형식을 따릅니다.
- 검증 실패 → `400` `{"errors":{"필드":"메시지"}}`
- 그 외 에러 → 해당 상태 코드 + `{"message":"..."}`

| # | 기능 | 요청 | 성공 | 실패 |
|---|------|------|------|------|
| 1 | 생성 | `POST /api/todos` `{"title":"공부","description":"스프링"}` | `201` `{"id":1,"title":"공부","description":"스프링","done":false}` | title 공백 → `400` (`errors.title`) / title 중복 → `409` |
| 2 | 단건 조회 | `GET /api/todos/{id}` | `200` 위와 같은 Todo | `404` |
| 3 | 수정 | `PUT /api/todos/{id}` `{"title":"..","description":".."}` | `200` 수정된 Todo | `404` (제목 검증/중복 규칙은 생성과 동일) |
| 4 | 완료 처리 | `PATCH /api/todos/{id}/done` | `200` (`done:true`) | `404` |
| 5 | 삭제 | `DELETE /api/todos/{id}` | `204` | `404` |
| 6 | 목록 (페이징) | `GET /api/todos?page=0&size=10` | `200` 아래 형식 | |
| 7 | 목록 (필터) | `GET /api/todos?done=true` / `done=false` | 완료 여부로 필터, 생략하면 전체 | |

목록 응답 형식 (정렬은 **id 오름차순**, `page` 기본 0, `size` 기본 10)
```json
{
  "content": [ {"id":1,"title":"t1","description":"..","done":false}, ... ],
  "page": 0,
  "size": 2,
  "totalElements": 3,
  "totalPages": 2
}
```

## 설계 가이드 (참고)

```
com.study.lesson10
├─ Todo                       엔티티 (title 은 unique, done 기본 false)
├─ TodoRepository             JpaRepository + existsByTitle, findByDone(Pageable) ...
├─ TodoService                @Transactional, 중복 검사, 예외 던지기
├─ TodoController             요청/응답 변환만
├─ TodoRequest / TodoResponse / PageResponse   DTO
├─ TodoNotFoundException, DuplicateTitleException
└─ GlobalExceptionHandler     예외 → 400/404/409 변환
```

진행 순서 추천 (작은 단계로, 테스트를 하나씩 통과시키기)
1. `Todo` 엔티티 + `TodoRepository`
2. 생성(1번) → 단건 조회(2번)
3. 검증과 예외 처리기: 400 / 404 / 409
4. 수정, 완료, 삭제
5. 목록 + 페이징 + 필터

```bash
./gradlew :lesson10-mini-project:test
./gradlew :lesson10-mini-project:test --tests '*TodoApiTest.생성'     # 하나씩
```

## 힌트
- 수정 시 **자기 자신의 제목**은 중복이 아닙니다 → `existsByTitleAndIdNot(title, id)`
- 페이지 번호/크기는 `@RequestParam(defaultValue = ...)`, `PageRequest.of(page, size, Sort.by("id"))`
- `done` 필터는 `Boolean`(null 허용) 으로 받으면 "생략"을 구분할 수 있습니다
- 막히면 `solutions/lesson10-mini-project/` 를 참고하되, **먼저 30분은 스스로** 해 보세요

➡️ [EXERCISE.md](EXERCISE.md)
