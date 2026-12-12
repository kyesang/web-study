# 4강. 설정과 프로파일

## 학습 목표
- `application.yml` 로 애플리케이션을 설정한다.
- `@Value` 와 `@ConfigurationProperties` 의 차이를 알고 쓴다.
- 프로파일(dev/prod)로 환경별 설정을 분리한다.

## 1. application.yml
`src/main/resources/application.yml` 은 Spring Boot 가 시작할 때 자동으로 읽는 설정 파일입니다.

```yaml
server:
  port: 9090                  # Boot 가 미리 정의한 설정
spring:
  application:
    name: my-app
study:
  name: web-study             # 내가 정의한 설정
  max-items: 5
```

yml 작성 규칙
- 계층은 **공백 들여쓰기**로 표현합니다. (탭 금지)
- `키: 값` 에서 콜론 뒤에 **공백이 필요**합니다.
- 같은 키를 두 번 쓰면 시작 시 에러가 납니다.

옛 형식인 `application.properties` (`study.name=web-study`) 도 여전히 지원합니다. 코드에서 읽는 키 이름(`study.name`)은 두 형식이 같습니다. 같은 위치에 두 파일이 모두 있으면 `.properties` 가 우선하므로 하나만 두세요.

## 2. 값 읽기 ① — `@Value`
```java
@Value("${study.name}")                    // 키가 없으면 시작 시 에러
private String name;

@Value("${study.greeting:안녕하세요}")       // 콜론 뒤는 기본값
private String greeting;
```
간단하지만 설정이 많아지면 문자열 키가 여기저기 흩어져 오타에 취약합니다.

## 3. 값 읽기 ② — `@ConfigurationProperties` (권장)
관련된 설정을 하나의 타입으로 묶어 **타입 안전하게** 받습니다.

```java
@ConfigurationProperties(prefix = "study")
public record StudyProperties(String name, int maxItems) {}
```

빈으로 등록해야 합니다. 둘 중 하나를 선택하세요.

```java
@SpringBootApplication
@ConfigurationPropertiesScan          // (A) 패키지 안의 @ConfigurationProperties 를 자동 스캔
public class Lesson04Application { ... }

@EnableConfigurationProperties(StudyProperties.class)   // (B) 설정 클래스에서 명시
```

- `study.max-items`(kebab-case) ↔ `maxItems`(camelCase) 는 **relaxed binding** 으로 자동 연결됩니다.
- 숫자/불리언/`Duration`/`List` 등으로 변환해 주고, 타입이 안 맞으면 시작 시점에 실패합니다.
- 주입은 일반 빈처럼 생성자로 받으면 됩니다.

```java
public InfoController(StudyProperties props) { this.props = props; }
```

## 4. 프로파일(Profile)
환경(개발/운영/테스트)마다 다른 설정이 필요할 때 사용합니다.

```
application.yml          # 공통 (항상 로드)
application-dev.yml      # dev 프로파일일 때 추가 로드 (같은 키는 덮어씀)
application-prod.yml     # prod 프로파일일 때
```

활성화 방법
```bash
./gradlew :lesson04-config:bootRun --args='--spring.profiles.active=dev'
SPRING_PROFILES_ACTIVE=dev ./gradlew :lesson04-config:bootRun
```
```yaml
spring:
  profiles:
    active: dev       # application.yml 에 고정해 둘 수도 있음
```
테스트에서는 `@ActiveProfiles("dev")`.

코드에서 특정 프로파일일 때만 빈 등록:
```java
@Component
@Profile("dev")
public class DevDataLoader { ... }
```

## 5. 설정 우선순위 (높은 것이 이김)
1. 커맨드라인 인자 `--server.port=8081`
2. 환경변수 `SERVER_PORT=8081`
3. `application-{profile}.yml`
4. `application.yml`
5. 코드 안의 기본값(`@Value` 의 `:기본값`)

→ 같은 코드를 **빌드 한 번**으로 여러 환경에 배포할 수 있게 해 주는 장치입니다. 비밀번호/API 키는 파일에 커밋하지 말고 환경변수로 주입하세요. (Git 연습과도 연결됩니다!)

## 핵심 정리
- 간단한 값 하나는 `@Value`, 묶음은 `@ConfigurationProperties`
- 환경별 차이는 `application-{profile}.yml`
- 비밀 값은 저장소에 올리지 않는다

➡️ [EXERCISE.md](EXERCISE.md)
