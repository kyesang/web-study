# 7강 문제

## 문제 1. 엔티티 매핑
[Book](src/main/java/com/study/lesson07/Book.java) 을 JPA 엔티티로 만드세요.
- `@Entity`
- `id` 에 `@Id` + `@GeneratedValue(strategy = GenerationType.IDENTITY)`
- (선택) `title` 에 `@Column(nullable = false)`

```bash
./gradlew :lesson07-jpa-basic:test
```
처음 실행하면 `Not a managed type: class ...Book` 오류로 **전부 실패**합니다. 엔티티가 아니라는 뜻이에요. 에러 메시지를 읽는 연습입니다.

## 문제 2. SQL 읽기
테스트를 통과시킨 뒤, 콘솔(또는 `lesson07-jpa-basic/build/reports/tests`)에서 Hibernate 가 만든 SQL 을 찾아보세요.
- `create table book (...)`
- `insert into book ...`
- **변경 감지 테스트**에서 `save()` 를 호출하지 않았는데 `update book set ...` 이 찍히나요?

## 문제 3. 실험
1. `title` 에 `@Column(nullable = false)` 를 붙이고 `new Book(null, "a", 1)` 을 `save` 하는 테스트를 하나 직접 추가해 보세요. 어떤 예외가 나나요?
2. `Book` 의 기본 생성자를 지우면 어떤 오류가 나는지 확인해 보세요. (확인 후 `git restore`)
3. `application.yml` 의 `ddl-auto` 를 `none` 으로 바꾸면 테스트가 어떻게 되나요? 왜일까요?

## 도전 문제 (테스트 없음)
- `Book` 에 `LocalDate publishedDate` 필드를 추가해 보세요.
- H2 콘솔을 켜서 데이터를 직접 보세요: 의존성 `implementation 'org.springframework.boot:spring-boot-h2console'` + `application.yml` 에 `spring.h2.console.enabled: true` (계층으로 작성) → `http://localhost:8080/h2-console` (JDBC URL 은 시작 로그의 `jdbc:h2:mem:...`)

---

## 🌱 Git 연습: `revert` 로 안전하게 취소
이미 **push 한(공유된) 커밋**을 취소할 때는 히스토리를 지우지 않고 "취소하는 새 커밋" 을 만듭니다.

```bash
git switch main && git pull
git switch -c lesson07-jpa-basic

# 문제를 풀고 커밋
git add lesson07-jpa-basic
git commit -m "feat(lesson07): Book 엔티티 매핑"

# 일부러 잘못된 커밋 하나 만들기
sed -i '' 's/ddl-auto: create-drop/ddl-auto: none/' lesson07-jpa-basic/src/main/resources/application.yml
git commit -am "chore(lesson07): ddl-auto 를 none 으로 변경"
git push -u origin lesson07-jpa-basic

# 아차! 위 설정 커밋을 취소해야 한다 → revert
git log --oneline                          # 취소할 커밋 해시 확인
git revert <그 커밋 해시>                    # 에디터가 열리면 저장하고 닫기
git log --oneline                          # "Revert ..." 커밋이 하나 더 생긴 것을 확인
git push
```
그리고 PR → 머지.

**reset vs revert**

| | `reset` | `revert` |
|-|---------|----------|
| 히스토리 | 커밋을 **지움** | 취소하는 **새 커밋을 추가** |
| 이미 push 한 커밋 | ❌ 위험 (force push 필요) | ✅ 안전 |
| 용도 | 내 로컬에서만의 정리 | 공유된 브랜치의 취소 |

**체크리스트**
- [ ] `git log` 에서 원래 커밋과 Revert 커밋이 둘 다 남아있음을 확인했다
- [ ] 언제 `reset` 이 아니라 `revert` 를 써야 하는지 설명할 수 있다
