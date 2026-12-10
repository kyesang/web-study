# 6강 도전 문제 답

> 코드: [challenge/](challenge) (`build.gradle` 에 validation 의존성 추가 포함), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson06/ChallengeTest.java) (통과 확인)

적용하려면 정답 파일 대신 `challenge/` 쪽의 `TodoController`, `TodoRequest`, 모듈 `build.gradle` 을 사용하세요.

## 1. `PATCH /todos/{id}/done`
`PUT` 은 **전체 교체**(title, done 을 모두 보냄), `PATCH` 는 **일부만 변경**입니다. "완료 처리" 는 보낼 데이터가 없는 상태 전이라서 `PATCH /todos/{id}/done` 으로 표현했습니다. 없는 id 는 404.

## 2. `GET /todos?done=true`
```java
@GetMapping
public List<Todo> findAll(@RequestParam(required = false) Boolean done) {
    return store.values().stream()
            .filter(todo -> done == null || todo.done() == done)
            .sorted(Comparator.comparing(Todo::id))
            .toList();
}
```
- `boolean` 이 아니라 **`Boolean`(래퍼)** 인 이유: 파라미터를 생략하면 `null` 이 되어 "필터 없음" 과 "false" 를 구분할 수 있기 때문입니다. `boolean` 이면 생략 시 오류가 납니다.
- `ConcurrentHashMap` 은 순서를 보장하지 않으므로 `sorted` 를 추가했습니다.

## 3. 검증 적용
- 모듈 `build.gradle` 에 `spring-boot-starter-validation` 추가
- `TodoRequest(@NotBlank String title, boolean done)` + 컨트롤러 파라미터에 `@Valid`
- 5강의 `@RestControllerAdvice` 가 없어도 **스프링 기본 처리로 400** 이 됩니다. (형식은 기본 오류 JSON) 5강 방식으로 응답을 통일하고 싶다면 `GlobalExceptionHandler` 를 가져오면 됩니다.

## 4. 서버를 재시작하면 데이터가 사라지는 이유와 7강
데이터가 JVM 메모리(`Map`)에만 있기 때문입니다. 7강에서는 `Map` 대신 **DB(H2) + JPA Repository** 를 사용합니다. (H2 는 메모리 DB 라서 앱을 끄면 사라지지만, 운영에서는 MySQL/PostgreSQL 같은 파일 기반 DB 로 바꾸면 유지됩니다. 코드는 거의 그대로입니다.) 그리고 `AtomicLong` 으로 직접 하던 id 발급도 `@GeneratedValue` 가 대신해 줍니다.
