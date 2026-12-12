# 1강. Spring Boot 시작하기

## 학습 목표
- Spring Boot 가 무엇을 해 주는지 설명할 수 있다.
- 프로젝트 구조와 `@SpringBootApplication` 의 역할을 안다.
- 간단한 HTTP 엔드포인트를 만들고 실행/테스트할 수 있다.

## 1. Spring Boot 란?
Spring Framework 로 웹 애플리케이션을 만들려면 원래 설정할 것이 아주 많았습니다.
Spring Boot 는 아래 세 가지로 그 부담을 줄여 줍니다.

| 기능 | 설명 |
|------|------|
| **Starter** | `spring-boot-starter-webmvc` 한 줄이면 웹 개발에 필요한 라이브러리 묶음이 들어옵니다. |
| **자동 설정 (Auto-configuration)** | 클래스패스에 있는 라이브러리를 보고 알맞은 설정을 자동으로 해 줍니다. |
| **내장 서버** | Tomcat 이 내장되어 있어 `main()` 만 실행하면 서버가 뜹니다. (war 배포 불필요) |

## 2. 프로젝트 구조

```
lesson01-hello/
├─ build.gradle                      # 의존성 (루트 build.gradle 의 공통 설정을 상속)
└─ src
   ├─ main
   │  ├─ java/com/study/lesson01
   │  │   ├─ Lesson01Application.java   # 시작점 (main)
   │  │   └─ HelloController.java
   │  └─ resources/application.yml   # 설정 파일
   └─ test/java/...                    # 테스트
```

## 3. `@SpringBootApplication`

```java
@SpringBootApplication
public class Lesson01Application {
    public static void main(String[] args) {
        SpringApplication.run(Lesson01Application.class, args);
    }
}
```

`@SpringBootApplication` 은 세 어노테이션의 합성입니다.

- `@SpringBootConfiguration` — 이 클래스가 설정 클래스임을 표시
- `@EnableAutoConfiguration` — 자동 설정 켜기
- `@ComponentScan` — **이 클래스가 있는 패키지와 그 하위 패키지**에서 `@Component`, `@Controller` 등을 찾아 빈으로 등록

> ⚠️ 그래서 Application 클래스는 보통 최상위 패키지에 둡니다. 다른 패키지에 있는 컨트롤러는 스캔되지 않습니다.

## 4. 첫 번째 엔드포인트

```java
@RestController                 // 이 클래스의 메서드 반환값을 HTTP 응답 본문으로 쓴다
public class HelloController {

    @GetMapping("/hello")       // GET /hello 요청을 이 메서드가 처리
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) {   // URL 의 {name} 부분을 파라미터로
        return "Hello, " + name + "!";
    }
}
```

- `@RestController` = `@Controller` + `@ResponseBody`. 문자열은 그대로, 객체는 JSON 으로 변환되어 응답됩니다.
- `@GetMapping` 은 `@RequestMapping(method = GET)` 의 축약형. (`@PostMapping`, `@PutMapping`, `@DeleteMapping` … 도 있음)

## 5. 실행해 보기

```bash
./gradlew :lesson01-hello:bootRun
# 다른 터미널에서
curl http://localhost:8080/hello
curl http://localhost:8080/hello/Kim
```

서버 포트를 바꾸려면 `src/main/resources/application.yml` 에 다음을 적습니다.

```yaml
server:
  port: 9090
```

## 6. 테스트 맛보기

```java
@SpringBootTest          // 전체 스프링 컨텍스트를 띄워서 테스트
@AutoConfigureMockMvc    // 실제 서버 없이 HTTP 요청을 흉내내는 MockMvc 준비
class HelloControllerTest {
    @Autowired MockMvc mockMvc;

    @Test
    void hello() throws Exception {
        mockMvc.perform(get("/hello"))
               .andExpect(status().isOk())
               .andExpect(content().string("Hello, Spring Boot!"));
    }
}
```

이 방식(`MockMvc`)은 이후 모든 레슨의 테스트에서 쓰입니다. 지금은 "요청을 보내고 응답을 검증한다" 정도로만 이해하면 충분합니다.

## 핵심 정리
- Boot = Starter + 자동 설정 + 내장 서버
- `@SpringBootApplication` 이 붙은 클래스의 패키지부터 컴포넌트 스캔
- `@RestController` + `@GetMapping` 으로 API 를 만든다

➡️ 이제 [EXERCISE.md](EXERCISE.md) 로 이동하세요.
