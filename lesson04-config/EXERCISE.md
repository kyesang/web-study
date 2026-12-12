# 4강 문제

## 문제 1. 기본 설정 추가
[application.yml](src/main/resources/application.yml) 에 다음을 추가하세요.
```yaml
study:
  name: web-study
  max-items: 5
```

## 문제 2. `@ConfigurationProperties`
1. [StudyProperties](src/main/java/com/study/lesson04/StudyProperties.java) 에 `@ConfigurationProperties(prefix = "study")` 를 붙이세요.
2. `Lesson04Application` 에 `@ConfigurationPropertiesScan` 을 붙여 빈으로 등록하세요.

## 문제 3. 컨트롤러
[InfoController](src/main/java/com/study/lesson04/InfoController.java)
- `GET /info` → `{"name":"web-study","maxItems":5}` (`StudyProperties` 주입)
- `GET /greeting` → `study.greeting` 설정 값. 설정이 없으면 `안녕하세요` (`@Value` + 기본값 문법)

## 문제 4. dev 프로파일
`src/main/resources/application-dev.yml` 파일을 **새로 만들어서** 다음을 넣으세요.
```yaml
study:
  name: dev-study
  greeting: Hi, dev
```
- dev 에서는 `name` 과 `greeting` 이 바뀌고, 정의하지 않은 `max-items` 는 기본 설정의 5 를 그대로 씁니다.

```bash
./gradlew :lesson04-config:test
./gradlew :lesson04-config:bootRun --args='--spring.profiles.active=dev'   # curl localhost:8080/info
```

## 도전 문제 (테스트 없음)
- `StudyProperties` 에 `List<String> tags` 를 추가하고 `application.yml` 의 `study.tags` 목록(`java`, `spring`, `git`)으로 받아 보세요.
- `@Profile("dev")` 가 붙은 `CommandLineRunner` 빈을 만들어서 dev 일 때만 시작 로그에 문구를 출력해 보세요.
- 포트를 환경변수로 바꿔 보세요: `SERVER_PORT=9999 ./gradlew :lesson04-config:bootRun`

---

## 🌱 Git 연습: 변경 확인과 되돌리기 (커밋 전)
```bash
git switch main && git pull
git switch -c lesson04-config
```

1. 문제를 푸는 도중 `git status`, `git diff` 를 수시로 실행해 내 변경을 확인하세요.
2. 일부러 `application.yml` 의 `max-items` 를 `999` 로 바꿔 보고 **저장한 뒤**:
   ```bash
   git diff                                   # 뭐가 바뀌었는지
   git restore lesson04-config/src/main/resources/application.yml   # 마지막 커밋 상태로 복구
   ```
   → ⚠️ `restore` 는 커밋하지 않은 변경을 **영구히 지웁니다.** (연습이라 안전한 이유: 다시 쓰면 됨)
3. 다 풀었으면 **파일을 나눠서** 두 번 커밋해 보세요. (의미 단위로 커밋 쪼개기)
   ```bash
   git add lesson04-config/src/main/resources lesson04-config/src/main/java/com/study/lesson04/StudyProperties.java lesson04-config/src/main/java/com/study/lesson04/Lesson04Application.java
   git commit -m "feat(lesson04): StudyProperties 바인딩 설정"
   git add lesson04-config
   git commit -m "feat(lesson04): info/greeting API 와 dev 프로파일"
   ```
4. `git log --oneline` 과 `git show HEAD` 로 커밋 내용을 확인한 뒤 PR → 머지 (3강과 동일).

**체크리스트**
- [ ] `git diff` 와 `git diff --staged` 의 차이를 설명할 수 있다
- [ ] `git restore` 와 `git restore --staged` 의 차이를 안다
