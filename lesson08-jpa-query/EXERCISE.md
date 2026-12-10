# 8강 문제

## 문제 1. Repository 쿼리 9개 만들기
[MemberRepository](src/main/java/com/study/lesson08/MemberRepository.java) 에는 `default` 로 막아 둔 "빈 껍데기" 메서드 9개가 있습니다.
**default 구현을 지우고 추상 메서드 선언으로 바꿔서** 완성하세요. (이름 규칙 또는 `@Query`)

| # | 메서드 | 요구사항 |
|---|--------|----------|
| 1 | `findByName` | 이름 일치 |
| 2 | `findByAgeGreaterThanEqual` | 나이 이상 |
| 3 | `findByCityOrderByAgeDesc` | 도시 일치, 나이 내림차순 |
| 4 | `existsByName` | 존재 여부 |
| 5 | `countByCity` | 도시별 개수 |
| 6 | `search` | 이름에 keyword 포함 (`@Query`) |
| 7 | `findByCity(city, pageable)` | 페이징 |
| 8 | `findByTeamName` | 팀 이름으로 조회 |
| 9 | `findAllWithTeam` | fetch join (`@Query`) |

```bash
./gradlew :lesson08-jpa-query:test
```
한꺼번에 하지 말고 **한 개씩 바꾸고 해당 테스트만** 돌려 보세요.
```bash
./gradlew :lesson08-jpa-query:test --tests '*MemberRepositoryTest.이름으로_조회'
```

## 문제 2. N+1 눈으로 확인하기
1. 테스트 클래스 맨 아래에 직접 테스트를 하나 추가합니다.
   ```java
   @Test
   void n_plus_1_관찰() {
       memberRepository.findAll().forEach(m -> m.getTeam().getName());
   }
   ```
2. 실행 후 `select` 가 몇 번 출력되는지 세어 보세요. (회원 5명, 팀 2개 → 1 + 2 번)
3. `findAll()` 대신 `findAllWithTeam()` 으로 바꾸면 select 가 몇 번으로 줄어드나요?

## 도전 문제 (테스트 없음)
- `findTop2ByOrderByAgeDesc()` 로 나이가 가장 많은 2명을 조회해 보세요.
- `findByCityAndAgeBetween(String city, int from, int to)` 를 만들고 테스트를 추가하세요.
- `Slice<Member>` 와 `Page<Member>` 로 바꿨을 때 SQL 로그에서 `count` 쿼리가 있고 없고를 비교해 보세요.
- (심화) `Team` 에 `@OneToMany(mappedBy = "team") List<Member> members` 를 추가해 양방향으로 만들어 보세요.

---

## 🌱 Git 연습: 충돌(conflict) 해결
일부러 충돌을 만들어 해결해 봅니다. 두 브랜치가 **같은 줄**을 다르게 고치면 Git 이 자동으로 합칠 수 없습니다.

```bash
git switch main && git pull
git switch -c lesson08-jpa-query
# 문제를 풀고 커밋
git add lesson08-jpa-query && git commit -m "feat(lesson08): MemberRepository 쿼리 메서드 구현"

# --- 충돌 시나리오 만들기 ---
# 1) main 에서 README 첫 줄 바꾸고 커밋 (다른 작업이 들어온 상황)
git switch main
sed -i '' '1s/.*/# web-study — Spring Boot 10강 (main 에서 수정)/' README.md
git commit -am "docs: README 제목 수정 (main)"

# 2) 브랜치에서 같은 줄을 다르게 수정
git switch lesson08-jpa-query
sed -i '' '1s/.*/# web-study — 스프링 부트 공부 저장소/' README.md
git commit -am "docs: README 제목 수정 (lesson08)"

# 3) 병합 → 충돌!
git merge main
git status                                  # both modified: README.md
```
README.md 를 열면 이런 표시가 있습니다.
```
<<<<<<< HEAD
# web-study — 스프링 부트 공부 저장소
=======
# web-study — Spring Boot 10강 (main 에서 수정)
>>>>>>> main
```
1. 둘 중 원하는 내용(또는 둘을 합친 내용)만 남기고 `<<<<<<<`, `=======`, `>>>>>>>` 줄을 **모두 지웁니다.**
2. 해결 표시 후 커밋:
   ```bash
   git add README.md
   git commit                                # 기본 병합 메시지 그대로 저장
   git log --oneline --graph --all           # 합쳐지는 모양 보기
   ```
3. `git push -u origin lesson08-jpa-query` → PR → 머지

> 중간에 포기하고 싶으면 `git merge --abort` 로 병합 이전 상태로 돌아갈 수 있습니다.
> VS Code 는 충돌 파일에서 "Accept Current / Incoming / Both" 버튼을 제공합니다. 직접 편집과 둘 다 해 보세요.

**체크리스트**
- [ ] 충돌 표식 3종의 의미를 안다 (HEAD = 지금 내 브랜치, 아래 = 가져오는 쪽)
- [ ] 충돌 해결 = 파일 수정 → `git add` → `git commit` 순서임을 안다
