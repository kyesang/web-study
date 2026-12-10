# 6강. REST API CRUD

## 학습 목표
- REST 의 자원(resource) 중심 설계를 이해한다.
- HTTP 메서드와 상태 코드를 알맞게 사용한 CRUD API 를 만든다.

## 1. REST 란?
**자원(명사)을 URL 로, 행위를 HTTP 메서드로** 표현하는 설계 스타일입니다.

| 동작 | 메서드 | URL | 성공 코드 |
|------|--------|-----|-----------|
| 목록 조회 | `GET` | `/todos` | 200 |
| 단건 조회 | `GET` | `/todos/{id}` | 200 / 없으면 404 |
| 생성 | `POST` | `/todos` | **201** + `Location` 헤더 |
| 전체 수정 | `PUT` | `/todos/{id}` | 200 |
| 부분 수정 | `PATCH` | `/todos/{id}` | 200 |
| 삭제 | `DELETE` | `/todos/{id}` | **204** (본문 없음) |

URL 설계 팁
- ✅ `/todos`, `/todos/3/comments` (복수형 명사) ❌ `/getTodos`, `/createTodo` (동사)
- 동작을 구분하는 건 URL 이 아니라 **HTTP 메서드**입니다.

## 2. 안전성과 멱등성
- `GET` 은 **안전**(서버 상태를 바꾸지 않음) + 멱등
- `PUT`, `DELETE` 는 **멱등**: 같은 요청을 여러 번 보내도 결과 상태가 같다
- `POST` 는 멱등이 아님: 보낼 때마다 새 자원이 생김

## 3. 생성 응답: 201 + Location
```java
@PostMapping
public ResponseEntity<Todo> create(@RequestBody TodoRequest request) {
    Todo todo = new Todo(sequence.incrementAndGet(), request.title(), request.done());
    store.put(todo.id(), todo);

    URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(todo.id()).toUri();     // 예: http://localhost:8080/todos/1
    return ResponseEntity.created(location).body(todo);
}
```
`Location` 헤더는 "새로 만든 자원은 여기서 볼 수 있다" 는 약속입니다.

## 4. 조회/수정/삭제와 404
```java
@GetMapping("/{id}")
public ResponseEntity<Todo> findOne(@PathVariable Long id) {
    Todo todo = store.get(id);
    return todo == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(todo);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
    return store.remove(id) == null ? ResponseEntity.notFound().build()
                                    : ResponseEntity.noContent().build();
}
```
> 5강에서 배운 방식대로 `NotFoundException` 을 던지고 `@RestControllerAdvice` 로 처리해도 됩니다. 이번에는 `ResponseEntity` 로 직접 연습해 보세요.

## 5. 동시성 메모
메모리 저장소는 `ConcurrentHashMap` + `AtomicLong` 으로 만들었습니다. 요청은 여러 스레드가 동시에 처리하고 컨트롤러는 싱글톤이므로, 일반 `HashMap`/`long` 은 위험합니다. (7강부터는 DB 가 이 문제를 풀어 줍니다.)

## 6. 개발 중 API 호출하기
```bash
curl -i -X POST localhost:8080/todos -H "Content-Type: application/json" -d '{"title":"공부","done":false}'
curl localhost:8080/todos
curl -i -X PUT localhost:8080/todos/1 -H "Content-Type: application/json" -d '{"title":"공부","done":true}'
curl -i -X DELETE localhost:8080/todos/1
```
IntelliJ 의 `.http` 파일이나 Postman 을 써도 좋습니다.

## 핵심 정리
- 자원은 명사 URL, 행위는 HTTP 메서드
- 생성 201+Location, 삭제 204, 없으면 404
- 저장소 상태는 스레드 안전하게

➡️ [EXERCISE.md](EXERCISE.md)
