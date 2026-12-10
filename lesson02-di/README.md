# 2강. IoC 컨테이너와 의존성 주입(DI)

## 학습 목표
- IoC / DI 가 무엇이고 왜 쓰는지 설명할 수 있다.
- `@Component`, `@Service` 로 빈을 등록하고 생성자 주입을 쓸 수 있다.
- 같은 타입의 빈이 여러 개일 때 어떻게 받는지 안다.

## 1. 문제 상황: 직접 `new` 하면?

```java
public class OrderService {
    private final EmailSender sender = new SmtpEmailSender();   // 구현체에 단단히 묶임
}
```

- 다른 구현(예: 테스트용 가짜 객체)으로 바꾸려면 코드를 고쳐야 합니다.
- 객체의 생성/생명주기를 모두 내가 관리해야 합니다.

## 2. IoC 와 DI
- **IoC (제어의 역전)**: 객체를 만들고 연결하는 제어권을 개발자가 아니라 **스프링 컨테이너**가 가진다.
- **DI (의존성 주입)**: 필요한 객체를 내가 만들지 않고 **밖에서 넣어 받는다.**
- 컨테이너가 관리하는 객체를 **빈(Bean)** 이라고 부릅니다.

```java
@Service
public class OrderService {
    private final EmailSender sender;

    public OrderService(EmailSender sender) {   // 생성자 주입
        this.sender = sender;
    }
}
```

## 3. 빈 등록 방법

| 방법 | 설명 |
|------|------|
| `@Component` | 일반적인 빈. 컴포넌트 스캔 대상 |
| `@Service` / `@Repository` / `@Controller` | `@Component` 의 의미 있는 별칭 (계층 표시) |
| `@Configuration` + `@Bean` | 외부 라이브러리 객체 등을 직접 만들어 등록할 때 |

```java
@Configuration
public class AppConfig {
    @Bean
    public Clock clock() { return Clock.systemDefaultZone(); }
}
```

## 4. 주입 방식 — 왜 생성자 주입인가?

```java
// ✅ 생성자 주입 (권장)
private final GreetingService service;
public MyController(GreetingService service) { this.service = service; }

// ❌ 필드 주입 (지양)
@Autowired private GreetingService service;
```

생성자 주입의 장점
1. `final` 로 불변 보장, 누락 시 컴파일 단계에서 발견
2. 스프링 없이도 `new MyController(fake)` 로 단위 테스트 가능
3. 순환 참조를 시작 시점에 발견
4. 생성자가 **하나뿐이면 `@Autowired` 생략 가능**

## 5. 같은 타입의 빈이 여러 개라면?

```java
public interface Greeter { String greet(String name); }

@Component class KoreanGreeter  implements Greeter { ... }
@Component class EnglishGreeter implements Greeter { ... }
```

`Greeter` 하나만 받으려 하면 "어떤 걸 줄까?" 하고 `NoUniqueBeanDefinitionException` 이 납니다. 해결책:

```java
// (1) 전부 받기 — 이번 문제에서 사용
public GreetingService(List<Greeter> greeters) { ... }

// (2) 이름/한정자로 고르기
public GreetingService(@Qualifier("koreanGreeter") Greeter greeter) { ... }

// (3) 기본값 지정: 구현체 하나에 @Primary
```

> 빈 이름은 기본적으로 클래스명의 첫 글자를 소문자로 한 것(`koreanGreeter`) 입니다.

## 6. 빈의 범위(scope)
기본은 **싱글톤**: 컨테이너 안에 인스턴스가 딱 하나. 그래서 빈에는 **요청별로 달라지는 상태(필드)를 두면 안 됩니다.**

## 핵심 정리
- 객체 생성/연결을 컨테이너에 맡기는 것이 IoC, 필요한 것을 주입받는 것이 DI
- `@Component` 계열로 등록, **생성자 주입**을 기본으로
- 같은 타입이 여럿이면 `List<T>`, `@Qualifier`, `@Primary`

➡️ [EXERCISE.md](EXERCISE.md)
