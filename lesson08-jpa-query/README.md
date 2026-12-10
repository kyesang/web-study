# 8강. JPA 쿼리와 연관관계

## 학습 목표
- 쿼리 메서드와 `@Query`(JPQL)로 원하는 조회를 만든다.
- 페이징/정렬을 적용한다.
- 다대일(`@ManyToOne`) 연관관계와 N+1 문제, fetch join 을 이해한다.

## 1. 쿼리 메서드 — 메서드 이름이 곧 쿼리
Repository 에 **이름 규칙대로** 메서드를 선언하면 Spring Data 가 JPQL 을 만들어 줍니다.

```java
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByName(String name);                       // where name = ?
    List<Member> findByAgeGreaterThanEqual(int age);            // where age >= ?
    List<Member> findByCityOrderByAgeDesc(String city);         // where city = ? order by age desc
    boolean existsByName(String name);                          // exists
    long countByCity(String city);                              // count
    List<Member> findByNameContaining(String keyword);          // like %keyword%
}
```

| 키워드 | 의미 | 키워드 | 의미 |
|--------|------|--------|------|
| `And`, `Or` | 조건 결합 | `Between` | 범위 |
| `LessThan`, `GreaterThan` | 비교 | `In` | 목록 포함 |
| `Like`, `Containing`, `StartingWith` | 문자열 | `IsNull`, `IsNotNull` | null 검사 |
| `OrderBy…Asc/Desc` | 정렬 | `findFirst3By…`, `findTopBy…` | 개수 제한 |

- 접두사: `findBy`, `existsBy`, `countBy`, `deleteBy`
- 속성 이름이 틀리면 **애플리케이션 시작 시** 에러로 알려주니 안전합니다.
- 조건이 길어지면 이름이 장황해집니다 → `@Query` 사용.

## 2. `@Query` (JPQL)
JPQL 은 **테이블이 아니라 엔티티**를 대상으로 하는 객체지향 쿼리입니다.

```java
@Query("select m from Member m where m.name like %:keyword%")
List<Member> search(@Param("keyword") String keyword);
```
- `Member` 는 테이블명이 아니라 **엔티티 클래스명**, `m.name` 은 **필드명**
- 이름 기반 파라미터 `:keyword` + `@Param`
- 네이티브 SQL 도 `@Query(value = "...", nativeQuery = true)` 로 가능

## 3. 페이징과 정렬
```java
Page<Member> findByCity(String city, Pageable pageable);

// 사용
Page<Member> page = repo.findByCity("seoul", PageRequest.of(0, 10, Sort.by("age").descending()));
page.getContent();        // 현재 페이지 데이터
page.getTotalElements();  // 전체 개수 (count 쿼리가 추가로 나감)
page.getTotalPages();
```
- 페이지 번호는 **0부터** 시작
- 전체 개수가 필요 없으면 `Slice<T>` (count 쿼리 생략), 컨트롤러에서는 `Pageable` 을 파라미터로 바로 받을 수도 있음 (`?page=0&size=10&sort=age,desc`)

## 4. 연관관계: `@ManyToOne`
```java
@Entity
public class Member {
    ...
    @ManyToOne(fetch = FetchType.LAZY)     // 여러 Member → 한 Team
    private Team team;                     // DB 에는 team_id 외래키 컬럼이 생김
}
```
- `findByTeamName("red")` 처럼 **연관 엔티티의 속성**도 이름 규칙으로 탐색 (`team.name`)
- **항상 `LAZY`** 로 시작하세요. (`@ManyToOne` 의 기본값은 EAGER 라서 명시가 필요)
- 연관관계의 "주인"은 **외래키를 가진 쪽(Many)**. 반대편(`@OneToMany(mappedBy=…)`)은 읽기 전용 거울입니다. (이번 예제에서는 단방향만 사용)

## 5. N+1 문제와 fetch join ★
```java
List<Member> members = memberRepository.findAll();          // 쿼리 1번 (회원 N명)
for (Member m : members) {
    System.out.println(m.getTeam().getName());               // LAZY 라서 팀을 처음 건드릴 때마다 쿼리!  → N번
}
```
총 **1 + N** 번의 쿼리 → 데이터가 많으면 성능 재앙.

해결: **fetch join** 으로 한 번에 같이 가져옵니다.
```java
@Query("select m from Member m join fetch m.team")
List<Member> findAllWithTeam();
```
이 외에 `@EntityGraph`, `@BatchSize` 도 있습니다. `show-sql` 로 쿼리 개수를 직접 세어 보는 게 가장 좋은 학습법이에요.

## 6. 테스트 설계 포인트
- `@BeforeEach` 에서 데이터를 만들고 `em.flush(); em.clear();` 로 1차 캐시를 비우고 시작 → 실제 쿼리 동작을 검증
- 연관 엔티티가 로딩되었는지는 `PersistenceUnitUtil.isLoaded(...)` 로 확인

## 핵심 정리
- 단순 조건은 쿼리 메서드, 복잡하면 `@Query`
- 페이징은 `Pageable` → `Page`
- 연관관계는 LAZY, 같이 필요하면 fetch join 으로 N+1 방지

➡️ [EXERCISE.md](EXERCISE.md)
