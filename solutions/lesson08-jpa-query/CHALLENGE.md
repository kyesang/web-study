# 8강 도전 문제 답

> 코드: [MemberRepository](challenge/src/main/java/com/study/lesson08/MemberRepository.java), [Team](challenge/src/main/java/com/study/lesson08/Team.java), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson08/ChallengeTest.java) (통과 확인)

## 문제 2. N+1 눈으로 확인하기 (직접 측정한 결과)
회원 5명, 팀 2개인 데이터에서 `m.getTeam().getName()` 을 전체 회원에 호출했을 때 `select` 문 수

| 방식 | select 수 | 내용 |
|------|-----------|------|
| `findAll()` | **3** | 회원 조회 1번 + 팀 조회 2번 (팀이 2개라서 **서로 다른 팀마다 1번**) |
| `findAllWithTeam()` (fetch join) | **1** | `member join team` 한 번에 |

"1 + N" 에서 N 은 **회원 수가 아니라 서로 다른 팀의 수**입니다. 같은 팀은 한 번 읽으면 1차 캐시에 있어서 다시 쿼리하지 않기 때문입니다. 그래도 팀이 1000개면 1001번의 쿼리가 나갑니다.

## 도전 1. `findTop2ByOrderByAgeDesc()`
```java
List<Member> findTop2ByOrderByAgeDesc();
```
`Top2`(개수 제한) + `OrderBy…Desc`(정렬). 조건(`By` 뒤)이 없으면 전체에서 뽑습니다.

## 도전 2. `findByCityAndAgeBetween`
```java
List<Member> findByCityAndAgeBetween(String city, int from, int to);
```
`Between` 은 양끝을 **포함**합니다. (`age >= from and age <= to`) 테스트에서 25~40 이면 25, 40 도 포함되는 점을 확인하세요.

## 도전 3. `Slice` vs `Page`
```java
Slice<Member> findSliceByCity(String city, Pageable pageable);
```
| | `Page<T>` | `Slice<T>` |
|-|-----------|------------|
| 전체 개수/전체 페이지 수 | 알 수 있음 (`count` 쿼리 **추가 실행**) | 모름 |
| 다음 페이지 여부 | 알 수 있음 | `hasNext()` 로 알 수 있음 (size+1 개를 조회해서 판단) |
| 적합한 곳 | 페이지 번호 UI | "더 보기" / 무한 스크롤 |

SQL 로그에서 `Page` 는 `select count(...)` 가 따로 보이고, `Slice` 는 안 보입니다. 데이터가 많을수록 count 쿼리가 비싸서 `Slice` 가 유리합니다.

## 도전 4. 양방향 연관관계
```java
// Team
@OneToMany(mappedBy = "team")
private List<Member> members = new ArrayList<>();
```
- `mappedBy = "team"` : "외래키 관리는 `Member.team` 쪽이 한다" 는 뜻. `Team.members` 는 **읽기 전용 거울**이라서 `team.getMembers().add(member)` 만 해서는 DB 에 반영되지 않습니다. 반드시 `member` 쪽의 `team` 을 세팅해야 합니다.
- `@OneToMany` 는 기본이 LAZY. `team.getMembers()` 를 처음 건드릴 때 쿼리가 나가므로 **트랜잭션 안에서** 접근해야 합니다. (`@DataJpaTest` 는 테스트가 트랜잭션이라 가능)
- 주의: 양방향 엔티티를 그대로 JSON 응답으로 내보내면 `Team → members → team → …` 무한 순환이 생깁니다. 9강에서 DTO 를 쓰는 이유 중 하나입니다.
