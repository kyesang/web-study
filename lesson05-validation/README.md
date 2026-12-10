# 5강. 검증(Validation)과 예외 처리

## 학습 목표
- Bean Validation 으로 요청 값을 검증한다.
- `@RestControllerAdvice` 로 예외를 한곳에서 일관된 응답으로 바꾼다.

## 1. 왜 검증이 필요한가
클라이언트가 보내는 값은 믿을 수 없습니다. 빈 이름, 잘못된 이메일, 음수 나이가 서비스 로직 깊은 곳에서 터지기 전에 **입구(컨트롤러)에서** 걸러야 합니다.

## 2. 의존성
`build.gradle`
```groovy
implementation 'org.springframework.boot:spring-boot-starter-validation'
```
(이 레슨 모듈에는 이미 들어 있습니다.)

## 3. 검증 어노테이션 (`jakarta.validation.constraints`)

| 어노테이션 | 의미 |
|------------|------|
| `@NotNull` | null 이 아님 |
| `@NotEmpty` | null/빈 문자열·컬렉션이 아님 |
| `@NotBlank` | null/빈 문자열/공백만 있는 문자열이 아님 (문자열에 가장 많이 사용) |
| `@Size(min, max)` | 길이/크기 범위 |
| `@Min`, `@Max` | 숫자 범위 |
| `@Positive`, `@PositiveOrZero` | 양수 / 0 이상 |
| `@Email` | 이메일 형식 |
| `@Pattern(regexp=…)` | 정규식 |

```java
public record SignupRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @Min(14) int age) {}
```

메시지 바꾸기: `@NotBlank(message = "이름은 필수입니다")`

## 4. 검증 실행: `@Valid`
```java
@PostMapping("/users")
public ResponseEntity<SignupRequest> signup(@Valid @RequestBody SignupRequest request) { ... }
```
`@Valid` 가 없으면 어노테이션은 장식일 뿐입니다. 검증에 실패하면 컨트롤러 메서드는 **호출되지 않고** `MethodArgumentNotValidException` 이 발생합니다.

## 5. 예외 처리: `@RestControllerAdvice`
예외마다 `try-catch` 를 컨트롤러에 흩뿌리지 않고 **전역 한 곳**에서 응답으로 변환합니다.

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError fe : e.getBindingResult().getFieldErrors()) {
            errors.put(fe.getField(), fe.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(Map.of("errors", errors));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
    }
}
```

결과
```json
// POST /users  {"name":"","email":"bad","age":1}  → 400
{"errors":{"name":"must not be blank","email":"must be a well-formed email address","age":"must be greater than or equal to 14"}}
// GET /users/99 → 404
{"message":"User not found: 99"}
```

## 6. 설계 팁
- **커스텀 예외**(`NotFoundException`)를 만들어 서비스에서 던지고, 응답 변환은 Advice 에서만 합니다. 서비스가 HTTP 를 몰라도 됩니다.
- 예외 → 상태 코드 매핑표를 한 파일에서 볼 수 있다는 것이 큰 장점입니다.
- 처리하지 못한 예외는 기본적으로 500 이 되며, 스택 트레이스를 응답에 노출하지 않도록 주의합니다.

## 핵심 정리
- 제약 어노테이션 + `@Valid` = 입구 검증
- `@RestControllerAdvice` + `@ExceptionHandler` = 일관된 에러 응답

➡️ [EXERCISE.md](EXERCISE.md)
