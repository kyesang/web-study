# 10강 자유 과제 예시 답

> 코드: [challenge/src](challenge/src), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson10/ChallengeTest.java), [DevProfileTest](challenge/src/test/java/com/study/lesson10/DevProfileTest.java), [TodoServiceTest](challenge/src/test/java/com/study/lesson10/TodoServiceTest.java) (모두 통과 확인, 기존 12개 인수 테스트도 그대로 통과)

자유 과제라서 정답은 하나가 아닙니다. 이건 **하나의 예시**로 보세요. 정답(`solutions/.../src/main`)의 파일을 challenge 쪽 파일로 교체하면 됩니다. (기존 API 는 하위 호환: `dueDate`, `priority` 를 안 보내도 동작)

## ☑ 제목 검색 `GET /api/todos?keyword=git`
```java
Page<Todo> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
Page<Todo> findByDoneAndTitleContainingIgnoreCase(boolean done, String keyword, Pageable pageable);
```
`done` 필터와 **조합**까지 지원하려니 메서드가 둘이 됩니다. 조건 조합이 더 늘어나면(마감일, 우선순위…) 메서드가 폭발하므로 그때는 **Specification** 이나 **Querydsl** 같은 동적 쿼리 도구를 씁니다.

## ☑ 마감일 `dueDate` 와 정렬
- `LocalDate dueDate` (null 허용)
- `GET /api/todos?sort=dueDate` → `Sort.Order.asc("dueDate").nullsLast()`, 마감일이 없는 항목은 맨 뒤
- **정렬 기준을 허용 목록(whitelist)으로 제한**했습니다. `sort` 값을 그대로 `Sort.by(sort)` 에 넘기면 엔티티에 없는 속성이 들어올 때 500 이 나고, 정렬 가능한 필드를 의도치 않게 노출하게 됩니다. (테스트 `허용되지_않은_정렬_값은_무시하고_id순`)

## ☑ 우선순위 `enum Priority`
```java
@Enumerated(EnumType.STRING)
@Column(nullable = false)
private Priority priority = Priority.MEDIUM;
```
**`EnumType.STRING` 을 꼭 지정하세요.** 기본값 `ORDINAL` 은 `0, 1, 2` 숫자로 저장해서, 나중에 enum 에 값을 중간에 끼워 넣거나 순서를 바꾸면 기존 데이터의 의미가 조용히 바뀝니다.

## ☑ dev 일 때만 샘플 데이터 3건
```java
@Component
@Profile("dev")
public class DevDataLoader implements CommandLineRunner {
    public void run(String... args) {
        if (todoRepository.count() > 0) return;   // 이미 있으면 건너뜀
        todoRepository.save(new Todo(...));  // x3
    }
}
```
실행: `./gradlew :lesson10-mini-project:bootRun --args='--spring.profiles.active=dev'`

## ☑ Mockito 서비스 단위 테스트
```java
@ExtendWith(MockitoExtension.class)
class TodoServiceTest {
    @Mock TodoRepository todoRepository;
    @InjectMocks TodoService todoService;

    @Test
    void 제목이_중복이면_저장하지_않고_예외() {
        when(todoRepository.existsByTitle("same")).thenReturn(true);
        assertThatThrownBy(() -> todoService.create(new TodoRequest("same", "d", null, null)))
                .isInstanceOf(DuplicateTitleException.class);
        verify(todoRepository, never()).save(any());   // "저장 호출이 없었다" 까지 검증
    }
}
```
스프링 컨텍스트도 DB 도 띄우지 않아 **수 밀리초**에 끝나고, 실패하면 원인이 서비스 로직 한 곳으로 좁혀집니다. 인수 테스트(HTTP 전체)와 역할이 다릅니다: 인수 테스트는 "계약이 지켜지나", 단위 테스트는 "이 로직의 분기가 맞나".

## ☑ 운영 프로파일 `application-prod.properties`
[challenge/src/main/resources/application-prod.properties](challenge/src/main/resources/application-prod.properties)
- `ddl-auto=validate` : 스키마를 만들거나 바꾸지 않고, **엔티티와 일치하는지만 검사**합니다. 운영 DB 를 코드가 멋대로 바꾸지 못하게 하는 안전장치입니다.
- `show-sql=false` : 운영 로그에 SQL 을 쏟아내지 않습니다.
- 접속 정보는 `${DB_URL}` 처럼 **환경변수로 주입**합니다. (4강: 비밀 값을 저장소에 올리지 않는다)
- ⚠️ `validate` 는 테이블을 만들어 주지 않으므로 임베디드 H2 에서 `prod` 로 실행하면 시작 시 실패합니다. 실제 DB 와 마이그레이션 도구(Flyway/Liquibase)가 있어야 완결됩니다. 그래서 이 프로파일은 테스트하지 않았습니다.
