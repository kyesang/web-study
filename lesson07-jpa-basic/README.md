# 7강. JPA 기초 — 엔티티와 Repository

## 학습 목표
- ORM/JPA 가 무엇인지 설명한다.
- `@Entity` 로 테이블과 매핑하고 `JpaRepository` 로 CRUD 를 한다.
- 영속성 컨텍스트와 변경 감지(dirty checking)의 개념을 이해한다.

## 1. JPA / Hibernate / Spring Data JPA
- **JPA**: 자바 객체와 관계형 DB 테이블을 매핑하는 **표준 명세**(ORM)
- **Hibernate**: JPA 의 대표 구현체 (Boot 기본)
- **Spring Data JPA**: JPA 위에서 Repository 인터페이스만으로 데이터 접근 코드를 거의 안 쓰게 해 주는 모듈

```
Controller → Service → Repository(인터페이스) → Hibernate → JDBC → DB(H2)
```

## 2. 의존성과 H2
```groovy
implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
runtimeOnly    'com.h2database:h2'      // 메모리 DB. 별도 설치 없이 학습용으로 최적
```
DB 연결 설정이 없어도 Boot 가 임베디드 H2 를 자동 설정합니다. (앱을 끄면 데이터가 사라집니다)

```properties
spring.jpa.show-sql=true                      # 실행되는 SQL 출력
spring.jpa.hibernate.ddl-auto=create-drop     # 시작 시 테이블 생성, 종료 시 삭제
```
> 운영 DB 에서는 `ddl-auto` 를 `none`/`validate` 로 두고 마이그레이션 도구(Flyway 등)를 씁니다.

## 3. 엔티티
```java
@Entity                                              // 이 클래스는 테이블과 매핑된다
public class Book {

    @Id                                              // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // DB 가 auto_increment 로 값 생성
    private Long id;

    @Column(nullable = false)                        // not null 제약
    private String title;
    private String author;
    private int price;

    protected Book() {}                              // JPA 가 요구하는 기본 생성자
    public Book(String title, String author, int price) { ... }
}
```

엔티티 작성 규칙
- 기본 생성자(최소 `protected`) 필수, `final` 클래스 불가
- 식별자(`@Id`)는 `Long` 같은 래퍼 타입 (저장 전에는 `null`)
- 무분별한 setter 대신 의미 있는 메서드(`changePrice`)로 상태 변경
- 테이블명/컬럼명은 기본적으로 `book`, `title` (카멜 → 스네이크 변환)

## 4. Repository
```java
public interface BookRepository extends JpaRepository<Book, Long> { }   // <엔티티, ID 타입>
```
구현체를 직접 만들지 않아도 아래 메서드가 생깁니다.

| 메서드 | 설명 |
|--------|------|
| `save(entity)` | 신규면 INSERT, 이미 있으면 UPDATE |
| `findById(id)` | `Optional<T>` 반환 |
| `findAll()` | 전체 조회 |
| `deleteById(id)` / `delete(entity)` | 삭제 |
| `count()`, `existsById(id)` | 개수 / 존재 여부 |

## 5. 영속성 컨텍스트와 변경 감지 ★
엔티티 매니저가 관리하는 **엔티티 보관소**를 영속성 컨텍스트(1차 캐시)라고 합니다. 트랜잭션 안에서:

```java
Book book = bookRepository.findById(1L).orElseThrow();   // 조회한 엔티티는 "관리 상태"
book.changePrice(5000);                                  // 값만 바꿨다
// save() 호출 안 해도, 트랜잭션이 끝날 때 Hibernate 가 변경을 감지해 UPDATE 를 실행한다
```
이것이 **변경 감지(dirty checking)** 입니다. `show-sql` 을 켜고 테스트를 돌려 보면 UPDATE 문이 찍히는 것을 볼 수 있습니다.

- `flush()`: 영속성 컨텍스트의 변경을 DB 에 SQL 로 반영
- `clear()`: 영속성 컨텍스트를 비움 → 다음 조회는 DB 에서 다시 읽음
- 테스트에서 `em.flush(); em.clear();` 를 쓰는 이유가 이것입니다. 안 하면 DB 가 아니라 1차 캐시를 읽고 있을 수 있어요.

## 6. `@DataJpaTest`
JPA 관련 빈만 로드하는 가벼운 슬라이스 테스트. 각 테스트는 트랜잭션 안에서 실행되고 **끝나면 롤백**되어서 데이터가 남지 않습니다.

## 핵심 정리
- 엔티티 = 테이블 매핑 클래스, Repository 인터페이스 = 구현 자동 생성
- 관리 중인 엔티티의 값 변경은 트랜잭션 종료 시 자동 UPDATE (변경 감지)
- `flush`/`clear` 로 DB 반영과 캐시를 구분해서 이해하기

➡️ [EXERCISE.md](EXERCISE.md)
