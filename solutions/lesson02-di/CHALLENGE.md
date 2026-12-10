# 2강 실험 답

2강의 "도전"은 코드가 아니라 **실험**이라 별도 코드 파일은 없습니다. 직접 해 본 뒤 결과를 맞춰 보세요. (실험 후에는 `git restore` 로 되돌립니다)

## 1. 단일 `Greeter` 로 받으면?
```java
public GreetingService(Greeter greeter) { ... }   // List<Greeter> → Greeter
```
앱/테스트 시작 시 컨텍스트 로딩이 실패하고 이런 메시지가 나옵니다.
```
NoUniqueBeanDefinitionException: No qualifying bean of type 'com.study.lesson02.Greeter' available:
expected single matching bean but found 2: englishGreeter,koreanGreeter
```
스프링이 "둘 중 누구를 줄까?" 를 결정하지 못해서 **시작 시점에** 실패합니다. (운영 중에 터지지 않는다는 점이 오히려 장점)

## 2. `@Primary`
```java
@Component
@Primary
public class KoreanGreeter implements Greeter { ... }
```
후보가 여럿이어도 `@Primary` 가 붙은 빈이 우선 선택돼서 에러가 사라집니다. (이름으로 고르고 싶으면 `@Qualifier("englishGreeter")`)

## 3. `@Bean` 으로 일본어 Greeter 추가
```java
@Configuration
public class JapaneseGreeterConfig {

    @Bean
    public Greeter japaneseGreeter() {
        return name -> "こんにちは、" + name + "さん";   // Greeter 는 메서드가 하나라 람다로 구현 가능
    }
}
```
이제 `Greeter` 빈이 **3개**가 됩니다.
- 테스트 `Greeter_구현체_2개가_빈으로_등록되어_있다` (기대값 2) 가 깨집니다.
- `GreetingService` 는 `List<Greeter>` 로 받으니 자동으로 3개의 인사를 모읍니다. → 컨트롤러 응답도 3개가 되어 `컨트롤러가_JSON_배열을_돌려준다` 도 깨집니다. (`containsInAnyOrder` 는 원소 개수까지 같아야 함)
- 요점: **새 구현체를 추가해도 `GreetingService` 코드는 한 줄도 안 바꿨다**는 것이 DI 의 이점입니다. (테스트 기대값만 현실에 맞게 고치면 됩니다)
