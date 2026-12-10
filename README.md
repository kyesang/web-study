# web-study — Spring Boot 10강

설명 읽기 → 예제(문제) 풀기 → 테스트로 확인 → Git/GitHub 에 올리기, 이 흐름으로 10강을 공부합니다.

- Spring Boot **4.0.x** / Java **17+** (JDK 19 에서 확인) / Gradle Wrapper 포함 (별도 설치 불필요)
- 레슨마다 독립된 Gradle 모듈이라, 한 레슨이 덜 끝나 있어도 다른 레슨에 영향이 없습니다.

## 커리큘럼

| 강 | 폴더 | 주제 | 핵심 키워드 |
|----|------|------|-------------|
| 1 | [lesson01-hello](lesson01-hello) | Spring Boot 시작하기 | `@SpringBootApplication`, `@RestController`, `@GetMapping` |
| 2 | [lesson02-di](lesson02-di) | IoC 컨테이너와 DI | `@Component`, `@Service`, 생성자 주입 |
| 3 | [lesson03-mapping](lesson03-mapping) | 요청 매핑과 응답 | `@RequestParam`, `@PathVariable`, `@RequestBody`, `ResponseEntity` |
| 4 | [lesson04-config](lesson04-config) | 설정과 프로파일 | `application.properties`, `@Value`, `@ConfigurationProperties`, profile |
| 5 | [lesson05-validation](lesson05-validation) | 검증과 예외 처리 | `@Valid`, Bean Validation, `@RestControllerAdvice` |
| 6 | [lesson06-rest-crud](lesson06-rest-crud) | REST API CRUD | HTTP 메서드/상태코드, 메모리 저장소 |
| 7 | [lesson07-jpa-basic](lesson07-jpa-basic) | JPA 기초 | `@Entity`, `JpaRepository`, 변경 감지 |
| 8 | [lesson08-jpa-query](lesson08-jpa-query) | JPA 쿼리와 연관관계 | 쿼리 메서드, `@Query`, 페이징, fetch join |
| 9 | [lesson09-layered](lesson09-layered) | 계층 구조와 트랜잭션 | Controller-Service-Repository, DTO, `@Transactional` |
| 10 | [lesson10-mini-project](lesson10-mini-project) | 미니 프로젝트 | 설계부터 직접 구현 (Todo API) |

## 공부 방법 (레슨마다 반복)

1. `lessonNN-.../README.md` — **설명**을 읽는다.
2. `lessonNN-.../EXERCISE.md` — **문제**를 확인하고, `src/main` 의 `TODO` 를 채운다.
3. 테스트로 확인한다. 처음에는 빨간불(실패)이 정상입니다. 초록불을 만드는 게 목표입니다.

   ```bash
   ./gradlew :lesson01-hello:test        # 해당 레슨 테스트만
   ./gradlew :lesson01-hello:bootRun     # 서버 직접 띄워 보기 (http://localhost:8080)
   ```
4. 막히면 먼저 README 의 힌트를 보고, 그래도 안 되면 `solutions/lessonNN-.../` 의 정답을 참고한다. 도전 문제 답은 같은 폴더의 `CHALLENGE.md` 에 있다.
5. **Git 연습**: EXERCISE.md 끝의 "Git 연습" 을 수행하고 GitHub 에 올린다. ([GIT_GUIDE.md](GIT_GUIDE.md))

> 테스트에는 `@Test` 메서드 이름에 한글을 썼습니다. 실패 메시지를 읽는 연습도 공부의 일부예요.

## 폴더 구조

```
web-study/
├─ README.md / GIT_GUIDE.md
├─ build.gradle, settings.gradle, gradlew   # 공통 빌드 설정
├─ lesson01-hello/ ... lesson10-mini-project/
│    ├─ README.md      # 설명
│    ├─ EXERCISE.md    # 문제 + Git 연습
│    └─ src/main, src/test   # TODO 가 들어있는 뼈대 + 테스트
└─ solutions/         # 정답 (컴파일 대상 아님, 막힐 때만 보기)
     └─ lessonNN-xxx/
          ├─ src/main        # 기본 문제의 정답
          ├─ CHALLENGE.md    # 도전 문제 답 + 설명
          └─ challenge/      # 도전 문제 코드 (테스트 포함, 통과 확인됨)
```

## 자주 쓰는 명령

```bash
./gradlew test --continue                 # 전체 테스트 (실패해도 끝까지)
./gradlew :lesson05-validation:test --tests '*UserControllerTest.이름이*'   # 특정 테스트만
./gradlew :lessonNN-xxx:test --rerun      # 캐시 무시하고 다시 실행
```

IDE(IntelliJ)에서는 루트 폴더를 Gradle 프로젝트로 열면 10개 모듈이 함께 보입니다.
