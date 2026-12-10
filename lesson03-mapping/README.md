# 3강. 요청 매핑과 응답 다루기

## 학습 목표
- URL·HTTP 메서드를 컨트롤러 메서드에 매핑한다.
- 쿼리 파라미터, 경로 변수, 요청 본문(JSON), 헤더를 받는다.
- `ResponseEntity` 로 상태 코드와 응답을 제어한다.

## 1. HTTP 요청의 구성 요소
```
POST /calc/multiply?debug=true HTTP/1.1      ← 메서드 + 경로 + 쿼리 스트링
X-Name: Kim                                   ← 헤더
Content-Type: application/json
                                              ← (빈 줄)
{"a":3,"b":4}                                 ← 본문(body)
```

## 2. 매핑 어노테이션
```java
@RestController
@RequestMapping("/calc")          // 클래스 레벨: 공통 경로 접두사
public class CalcController {

    @GetMapping("/add")           // GET /calc/add
    ...
    @PostMapping("/multiply")     // POST /calc/multiply
    ...
}
```
`@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping` 모두 `@RequestMapping` 의 축약형입니다.

## 3. 요청 데이터 받기

| 데이터 위치 | 어노테이션 | 예 |
|-------------|------------|----|
| 쿼리 파라미터 `?a=1&b=2` | `@RequestParam` | `@RequestParam int a` |
| 경로 변수 `/users/10` | `@PathVariable` | `@PathVariable Long id` |
| 요청 본문 JSON | `@RequestBody` | `@RequestBody MultiplyRequest req` |
| 요청 헤더 | `@RequestHeader` | `@RequestHeader("X-Name") String name` |

```java
@GetMapping("/power")
public int power(@RequestParam int base,
                 @RequestParam(defaultValue = "2") int exp) {   // 생략 가능 + 기본값
    return (int) Math.pow(base, exp);
}
```

- `@RequestParam` 은 기본이 **필수**입니다. 없으면 400. 선택으로 하려면 `required = false` 또는 `defaultValue`.
- 타입이 맞지 않으면(`a=abc` → int) 역시 400 입니다.
- 파라미터 이름이 변수명과 같으면 이름을 생략할 수 있습니다. (컴파일 시 `-parameters` 가 켜진 Boot/Gradle 기본 설정)

## 4. JSON ↔ 객체 (Jackson)
요청 본문 JSON 은 `@RequestBody` 로 객체가 되고, 반환 객체는 JSON 으로 변환됩니다. 자바 `record` 가 DTO 로 아주 잘 어울립니다.

```java
public record MultiplyRequest(int a, int b) {}
public record ResultResponse(int result) {}

@PostMapping("/multiply")
public ResultResponse multiply(@RequestBody MultiplyRequest req) {
    return new ResultResponse(req.a() * req.b());     // → {"result":12}
}
```

## 5. 상태 코드를 직접 제어: `ResponseEntity`
```java
@GetMapping("/divide")
public ResponseEntity<ResultResponse> divide(@RequestParam int a, @RequestParam int b) {
    if (b == 0) {
        return ResponseEntity.badRequest().build();            // 400, 본문 없음
    }
    return ResponseEntity.ok(new ResultResponse(a / b));       // 200 + 본문
}
```

자주 쓰는 정적 메서드: `ok()`, `created(uri)`, `noContent()`, `badRequest()`, `notFound()`, `status(HttpStatus.XXX)`.

## 6. 자주 쓰는 HTTP 상태 코드
| 코드 | 의미 | 언제 |
|------|------|------|
| 200 OK | 성공 | 조회/수정 성공 |
| 201 Created | 생성됨 | POST 로 새 리소스 생성 |
| 204 No Content | 본문 없는 성공 | 삭제 성공 |
| 400 Bad Request | 잘못된 요청 | 검증 실패, 파라미터 오류 |
| 404 Not Found | 없음 | 존재하지 않는 리소스 |
| 409 Conflict | 충돌 | 중복 등 |
| 500 Internal Server Error | 서버 오류 | 처리 못한 예외 |

## 7. curl 로 직접 호출하기
```bash
curl "http://localhost:8080/calc/add?a=1&b=2"
curl -X POST http://localhost:8080/calc/multiply -H "Content-Type: application/json" -d '{"a":3,"b":4}'
curl -i -H "X-Name: Kim" http://localhost:8080/calc/hello     # -i: 응답 헤더/상태줄도 출력
```

## 핵심 정리
- 요청의 어느 부분을 받느냐에 따라 `@RequestParam` / `@PathVariable` / `@RequestBody` / `@RequestHeader`
- 객체를 반환하면 JSON, 상태 코드까지 제어하려면 `ResponseEntity`

➡️ [EXERCISE.md](EXERCISE.md)
