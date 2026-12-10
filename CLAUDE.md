# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 프로젝트 성격

Spring Boot 10강 **학습용** 저장소입니다. 각 레슨의 `src/main` 은 `TODO` 가 들어있는 뼈대이고, 학습자가 직접 채워서 `src/test` 의 테스트를 통과시키는 방식입니다. 따라서 **테스트가 처음에 실패하는 것은 정상**입니다. (README.md 참고)

- Spring Boot 4.0.x / Java 17+ / Gradle Wrapper (`./gradlew`)
- 문서와 테스트 메서드 이름은 한글입니다. 새 문서·테스트도 같은 스타일을 따릅니다.

## 명령어

```bash
./gradlew :lesson01-hello:test                 # 한 레슨의 테스트만
./gradlew :lesson01-hello:bootRun              # 서버 실행 (http://localhost:8080)
./gradlew test --continue                      # 전체 테스트 (실패해도 끝까지)
./gradlew :lesson05-validation:test --tests '*UserControllerTest.이름이*'   # 특정 테스트만
./gradlew :lessonNN-xxx:test --rerun           # 캐시 무시하고 재실행
```

## 구조

- 루트 `build.gradle` 의 `subprojects {}` 블록이 모든 레슨 모듈에 공통 설정(Spring Boot 플러그인, `starter-webmvc`, JUnit Platform)을 적용합니다. 레슨별 `build.gradle` 에는 **추가 의존성만** 둡니다 (예: lesson07~10 은 `starter-data-jpa` + H2).
- 새 레슨을 추가하려면 `settings.gradle` 의 `include` 에 등록해야 합니다.
- 레슨은 서로 독립된 Gradle 모듈입니다 (`lessonNN-xxx/{README.md, EXERCISE.md, src/main, src/test}`). 패키지는 `com.study.lessonNN`.
- `solutions/lessonNN-xxx/` 는 정답 코드입니다. **`settings.gradle` 에 포함되지 않아 컴파일/테스트 대상이 아니며**, 정답과 뼈대 사이에서 `src/main` 만 대응됩니다. 레슨의 뼈대나 테스트를 바꾸면 정답도 함께 맞춰야 합니다.
- `solutions/lessonNN-xxx/CHALLENGE.md` 는 EXERCISE.md 의 도전 문제 답이고, 코드가 필요한 도전은 `solutions/lessonNN-xxx/challenge/{src,build.gradle}` 에 정답 위에 덮어쓰는 **교체 파일**로 들어 있습니다. 검증은 `src/main` 정답 → `challenge/` 순으로 모듈에 덮어쓴 뒤 `./gradlew test` 로 합니다 (전부 통과해야 함).
- 레슨 README.md 는 설명, EXERCISE.md 는 문제와 Git 연습입니다. Git 사용법은 `GIT_GUIDE.md` 에 있습니다.
