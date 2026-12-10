# 1강 도전 문제 답

> 코드: [challenge/src/main/.../HelloController.java](challenge/src/main/java/com/study/lesson01/HelloController.java), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson01/ChallengeTest.java) (모두 통과 확인)

## 1. `GET /time`
```java
@GetMapping("/time")
public String time() {
    return LocalDateTime.now().toString();   // 예: 2026-12-10T21:30:15.123
}
```

## 2. `GET /hello?lang=ko`
같은 경로 `/hello` 를 **새로 매핑하지 않고** 기존 메서드에 파라미터만 추가합니다. 같은 `GET /hello` 를 두 메서드에 매핑하면 시작할 때 `Ambiguous mapping` 오류가 납니다.

```java
@GetMapping("/hello")
public String hello(@RequestParam(defaultValue = "en") String lang) {
    return "ko".equals(lang) ? "안녕하세요, Spring Boot!" : "Hello, Spring Boot!";
}
```
`defaultValue` 가 있어서 파라미터 없이 호출하는 기존 테스트도 그대로 통과합니다.

## 문제 2 (실험) 답
- 포트를 9090 으로 바꾸면 `localhost:8080` 은 연결 거부, `localhost:9090` 에서만 응답합니다.
- 시작 로그의 `Tomcat started on port 9090 (http)` 와 `Started Lesson01Application in ... seconds` 줄을 찾으면 됩니다.
