# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 프로젝트 성격

Spring Boot 10강 **학습용** 저장소입니다. 각 레슨의 `src/main` 은 `TODO` 가 들어있는 뼈대이고, 학습자가 직접 채워서 `src/test` 의 테스트를 통과시키는 방식입니다. 따라서 **테스트가 처음에 실패하는 것은 정상**입니다. (README.md 참고)

- Spring Boot 4.0.x / Java 17+ / Gradle Wrapper (`./gradlew`)
- 문서와 테스트 메서드 이름은 한글입니다. 새 문서·테스트도 같은 스타일을 따릅니다.

## 학습 진행 방식 (레슨을 가르칠 때)

사용자가 "N강 시작" 처럼 레슨을 시작하면 아래 순서로 진행합니다.

1. **설명**: 해당 레슨 `README.md` 의 핵심을 짚어 주고, 풀어야 할 TODO 파일을 안내합니다.
2. **이해 확인 질문 시간** (설명이 끝난 뒤, **EXERCISE 를 풀러 가기 전에 반드시** 진행):
   - 레슨에서 **가장 중요한 핵심 개념만 추려서 최대 2개**의 질문을 합니다. (3개 이상 내지 않기) **한 번에 한 질문**씩 던지고 사용자의 답을 기다립니다. (질문을 한꺼번에 나열하지 않기)
   - 질문 유형은 개념("왜 ~인가?"), 코드 읽기("이 코드의 결과/문제점은?"), 상황 판단("이럴 땐 어떤 방법을 쓰나?") 중에서 가능하면 서로 다르게 고릅니다.
   - 질문 단계에서는 **정답을 미리 알려 주지 않습니다.** 사용자가 답하면 맞은 부분과 부족한 부분을 짚어 주고, 틀렸거나 막히면 정답 대신 **힌트**부터 줍니다.
   - 모든 질문을 마치면 이해한 부분과 보충이 필요한 부분을 짧게 정리하고, 그다음에 `EXERCISE.md` 로 넘어가도록 안내합니다.
   - 사용자가 건너뛰자고 하면 건너뜁니다.
3. **문제 풀이**: `EXERCISE.md` 와 테스트로 진행하고, 막히면 정답보다 힌트를 먼저 줍니다.
4. **Git 연습**: `EXERCISE.md` 끝의 Git 연습을 안내합니다. 커밋/푸시는 사용자가 직접 하게 하고 대신 실행하지 않습니다.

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
