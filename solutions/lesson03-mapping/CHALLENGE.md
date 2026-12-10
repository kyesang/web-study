# 3강 도전 문제 답

> 코드: [CalcController](challenge/src/main/java/com/study/lesson03/CalcController.java), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson03/ChallengeTest.java) (통과 확인)

## 1. `a` 를 빼먹고 호출하면?
```bash
curl -i "localhost:8080/calc/add?b=2"
# HTTP/1.1 400   (MissingServletRequestParameterException)
```
`@RequestParam` 은 기본이 필수라서 **400 Bad Request**. `a=abc` 처럼 타입이 안 맞아도 400 (`MethodArgumentTypeMismatchException`) 입니다. 두 경우 모두 테스트로 확인해 뒀습니다.

## 2. `GET /calc/sum?numbers=1,2,3,4`
```java
@GetMapping("/sum")
public int sum(@RequestParam List<Integer> numbers) {
    return numbers.stream().mapToInt(Integer::intValue).sum();   // 10
}
```
콤마로 구분된 문자열을 `List<Integer>` 로 스프링이 알아서 변환합니다. (`?numbers=1&numbers=2` 처럼 같은 이름을 반복해도 됨)

## 3. `GET /calc/echo`
```java
@GetMapping("/echo")
public String echo(@RequestHeader("User-Agent") String userAgent) {
    return userAgent;
}
```
`curl -H "User-Agent: my-agent/1.0" localhost:8080/calc/echo`. 헤더 이름은 대소문자를 구분하지 않습니다.
