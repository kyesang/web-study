# 2강 문제

## 문제 1. Greeter 구현체 만들기
- [KoreanGreeter](src/main/java/com/study/lesson02/KoreanGreeter.java): `greet("Kim")` → `안녕하세요, Kim님`
- [EnglishGreeter](src/main/java/com/study/lesson02/EnglishGreeter.java): `greet("Kim")` → `Hello, Kim`
- 두 클래스 모두 스프링 빈으로 등록하세요.

## 문제 2. GreetingService
[GreetingService](src/main/java/com/study/lesson02/GreetingService.java) 를 빈으로 등록하고, 생성자 주입된 모든 `Greeter` 의 결과를 모아 `greetAll(name)` 으로 반환하세요.

## 문제 3. GreetingController
[GreetingController](src/main/java/com/study/lesson02/GreetingController.java) 에 `GET /greetings/{name}` 을 만들어 JSON 배열을 응답하세요.

```bash
./gradlew :lesson02-di:test
```

테스트 중 `서비스는_주어진_Greeter_모두를_사용한다` 는 스프링 없이 `new GreetingService(List.of(...))` 로 만든다는 점에 주목하세요. 생성자 주입이라 가능한 일입니다.

## 문제 4. 실험 (테스트 없음)
1. `GreetingService` 의 생성자 파라미터를 `Greeter greeter` (단일) 로 바꾸고 앱/테스트를 실행해 `NoUniqueBeanDefinitionException` 을 직접 확인해 보세요.
2. `@Primary` 를 `KoreanGreeter` 에 붙이면 에러가 사라지는 것도 확인하세요. 실험 후 원래대로 되돌립니다. (`git restore` 를 연습하기 좋은 기회!)
3. `@Configuration` 클래스에 `@Bean` 으로 `Greeter` 를 하나 더(예: 일본어) 등록해 보세요. 테스트의 "2개" 기대는 깨질 거예요. 왜일까요?

---

## 🌱 Git 연습: 브랜치 만들고 병합
```bash
git switch -c lesson02-di             # 브랜치 생성 + 이동
git branch                            # 현재 브랜치 확인 (* 표시)

# ... 문제 풀기 ...
./gradlew :lesson02-di:test

git add lesson02-di
git commit -m "feat(lesson02): Greeter 빈 등록과 GreetingService 구현"

git switch main
git merge lesson02-di                 # fast-forward 로 병합됨
git log --oneline --graph --all       # 브랜치 그래프 보기
git branch -d lesson02-di             # 다 쓴 브랜치 삭제
git push                              # main 을 GitHub 에 반영
```

**생각해 보기**: `git merge` 후 메시지에 `Fast-forward` 라고 나왔나요? main 에 아무 새 커밋이 없을 때만 그렇게 됩니다. 8강에서 그렇지 않은 경우를 다룹니다.
