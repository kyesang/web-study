# 5강 도전 문제 답

> 코드: [challenge/src/main](challenge/src/main/java/com/study/lesson05), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson05/ChallengeTest.java) (통과 확인, 7개)

## 1~2. 한국어 메시지, `@Size`
```java
@NotBlank(message = "이름은 필수입니다")
@Size(min = 2, max = 10, message = "이름은 2~10자여야 합니다")
String name,
```
- 한 필드에 제약이 두 개 이상이면 **둘 다** 위반될 수 있습니다. (예: 빈 문자열 `""` 은 `@NotBlank` 와 `@Size(min=2)` 를 동시에 위반)
- 이번 핸들러는 `errors.put(필드, 메시지)` 라서 **같은 필드의 메시지 중 하나만** 남습니다. 모두 보여주려면 값을 `List<String>` 으로 모으면 됩니다.

## 3. `GET /users/abc` → 400
`{id}` 가 `long` 인데 `abc` 가 들어오면 `MethodArgumentTypeMismatchException`. 핸들러가 없으면 스프링 기본 처리로 400 이 되긴 하지만, 응답 형식이 우리 형식(`{"message":...}`)과 달라집니다. 핸들러를 추가해서 형식을 통일했습니다.

## 4. 처리 못 한 `Exception` → 500 고정 메시지
```java
@ExceptionHandler(Exception.class)
public ResponseEntity<Map<String, String>> handleUnexpected(Exception e) {
    log.error("처리되지 않은 예외", e);                       // 자세한 내용은 서버 로그에만
    return ResponseEntity.status(500).body(Map.of("message", "Internal error"));
}
```

**왜 상세 메시지를 응답에 넣으면 안 될까?** 예외 메시지에는 SQL, 테이블/컬럼 이름, 파일 경로, 내부 IP, 때로는 비밀번호까지 들어갈 수 있습니다. 공격자에게 내부 구조를 알려 주는 셈입니다. 테스트의 `/boom` 은 `"DB password is hunter2"` 라는 예외를 던지고, 응답에 `hunter2` 가 **없는지** 검사합니다.

### ⚠️ catch-all 의 함정 (이게 이 문제의 진짜 포인트)
`Exception` 을 전부 잡으면 **스프링이 원래 4xx 로 처리하던 예외들도 500 으로 바뀝니다.**

| 상황 | 원래 | catch-all 만 있으면 |
|------|------|---------------------|
| 없는 경로 (`NoResourceFoundException`) | 404 | **500** |
| 지원 안 하는 메서드 (`HttpRequestMethodNotSupportedException`) | 405 | **500** |
| 깨진 JSON (`HttpMessageNotReadableException`) | 400 | **500** |

그래서 정답 코드에는 이 세 예외를 위한 핸들러를 **따로** 두었습니다. (구체적인 핸들러가 `Exception` 핸들러보다 우선합니다.) 이렇게 일일이 쓰기 싫다면 `ResponseEntityExceptionHandler` 를 상속하는 방법도 있는데, 응답이 `ProblemDetail`(RFC 9457) 형식이라 이번 예제의 `{"message":...}` 형식과는 맞지 않아 쓰지 않았습니다.
