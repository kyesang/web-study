# 4강 도전 문제 답

> 코드: [challenge/src/main](challenge/src/main), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson04/ChallengeTest.java) (통과 확인)

## 1. `List<String> tags`
```yaml
study:
  tags:
    - java
    - spring
    - git
```
```java
@ConfigurationProperties(prefix = "study")
public record StudyProperties(String name, int maxItems, List<String> tags) {}
```
yml 목록이 `List<String>` 으로 바인딩됩니다. `tags: [java, spring, git]` 나 `tags: java,spring,git` 으로 써도 됩니다.

## 2. `@Profile("dev")` + `CommandLineRunner`
```java
@Component
@Profile("dev")
public class DevStartupRunner implements CommandLineRunner {
    @Override
    public void run(String... args) { log.info("★ dev 프로파일로 실행 중입니다."); }
}
```
- `CommandLineRunner` 는 **앱 시작이 끝난 직후** 한 번 실행됩니다.
- 기본 프로파일에서는 빈 자체가 만들어지지 않는 것을 테스트로 확인했습니다. (`context.containsBean("devStartupRunner")`)
- 직접 확인: `./gradlew :lesson04-config:bootRun --args='--spring.profiles.active=dev'` → 로그에 ★ 줄이 보임

## 3. 포트를 환경변수로
```bash
SERVER_PORT=9999 ./gradlew :lesson04-config:bootRun
```
`SERVER_PORT` → `server.port`. 환경변수 이름은 **대문자 + 언더스코어**로 바꾼 형태이고, `application.yml` 의 값보다 우선순위가 높습니다. (README 의 우선순위 표 참고)
