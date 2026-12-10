# 6강 문제

## 문제 1. Todo CRUD 완성
[TodoController](src/main/java/com/study/lesson06/TodoController.java) 의 위 주석 표대로 5개 엔드포인트를 구현하세요. (`Todo`, `TodoRequest` 레코드는 이미 있습니다.)

```bash
./gradlew :lesson06-rest-crud:test
```

> 뼈대 상태에서도 "404 가 나와야 하는 테스트" 일부는 우연히 통과합니다. 매핑이 없어서 404 가 나오기 때문이에요. 그래도 **전부 통과**하는 것이 목표이고, 이런 현상은 "테스트가 충분히 촘촘한가?" 를 생각해 보게 합니다.

## 문제 2. 직접 호출해 보기
`bootRun` 후 `curl` 로 생성 → 조회 → 수정 → 삭제를 한 번씩 해 보세요. 생성 응답의 `Location` 헤더(`curl -i`)를 확인하세요.

## 도전 문제 (테스트 없음)
- `PATCH /todos/{id}/done` 을 추가해 `done=true` 로만 바꿔 보세요.
- `GET /todos?done=true` 로 완료된 것만 필터링해 보세요. (`@RequestParam(required = false) Boolean done`)
- `title` 이 비었으면 400 이 되도록 5강의 검증을 적용해 보세요. (모듈 `build.gradle` 에 validation 의존성 필요)
- 서버를 재시작하면 데이터가 사라지는 걸 확인하고, 7강에서 그 문제가 어떻게 풀리는지 예상해 보세요.

---

## 🌱 Git 연습: 커밋 고치기 (`--amend`, `reset`)
아직 **push 하지 않은** 커밋은 고쳐 써도 안전합니다.

```bash
git switch main && git pull
git switch -c lesson06-rest-crud
```

1. **메시지 오타 고치기**
   ```bash
   git commit --allow-empty -m "feat(lesson06): 투두 CRUD 구현 (오타 이쓴 메시지)"
   git commit --amend -m "feat(lesson06): Todo CRUD 구현"      # 마지막 커밋 메시지 수정
   ```
2. **파일 빼먹은 커밋 보완하기**
   ```bash
   git add lesson06-rest-crud/src/main
   git commit -m "feat(lesson06): Todo CRUD 구현"
   # 앗, EXERCISE 도전 문제로 만든 파일을 빼먹었다!
   git add <빠뜨린 파일>
   git commit --amend --no-edit                                 # 같은 커밋에 합치기
   ```
3. **커밋 취소하되 작업은 남기기**
   ```bash
   git reset --soft HEAD~1      # 커밋만 취소, 변경은 staged 로 남음
   git status
   git commit -m "feat(lesson06): Todo CRUD 구현 (다시 커밋)"
   ```
   | 옵션 | 커밋 | 스테이징 | 작업 폴더 |
   |------|------|----------|-----------|
   | `--soft` | 취소 | 유지 | 유지 |
   | `--mixed`(기본) | 취소 | 취소 | 유지 |
   | `--hard` ⚠️ | 취소 | 취소 | **삭제** |

4. push → PR → 머지.

> ⚠️ **이미 push 한 커밋을 amend/reset 하면** 원격과 히스토리가 어긋나 `--force` 가 필요해집니다. 공유 브랜치에서는 하지 마세요. 그럴 땐 다음 7강의 `revert` 를 씁니다.

**체크리스트**
- [ ] `--amend` 는 "마지막 커밋을 새 커밋으로 교체" 라는 걸 안다 (커밋 해시가 바뀐다: `git log` 로 확인)
- [ ] `reset --soft/--mixed/--hard` 의 차이를 표 없이 설명할 수 있다
