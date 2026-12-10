# Git & GitHub 연습 가이드

스프링 공부와 함께 Git 을 익히는 것이 목표입니다. 레슨이 진행될수록 한 단계씩 어려운 Git 기능을 써 봅니다.
(각 레슨의 EXERCISE.md 맨 아래에 "Git 연습" 섹션이 있습니다.)

## 0. 먼저 알아둘 것

```
작업 폴더 (Working Directory)  --git add-->  스테이징 (Index)  --git commit-->  로컬 저장소  --git push-->  GitHub (원격)
                               <-git restore--                                  <--git pull/fetch--
```

- **커밋** = 현재 상태의 스냅샷 (되돌아갈 수 있는 저장 지점)
- **브랜치** = 커밋을 가리키는 움직이는 이름표. 기능 단위로 따로 작업하는 공간
- **원격(remote)** = GitHub 에 있는 저장소. 보통 이름이 `origin`

## 1. 최초 설정 (한 번만)

```bash
git config --global user.name  "내 이름"
git config --global user.email "GitHub 에 등록한 이메일"
git config --global init.defaultBranch main
git config --global pull.rebase false     # pull 시 merge 방식 (처음엔 이게 이해하기 쉬움)
gh auth status                            # GitHub CLI 로그인 확인 (이미 되어 있으면 OK)
```

## 2. 이 폴더를 저장소로 만들고 GitHub 에 올리기 (레슨 1 에서 수행)

```bash
cd ~/Projects/web-study
git init                                  # 이 폴더를 git 저장소로
git status                                # 어떤 파일이 추적 안 되고 있는지 확인
git add .gitignore README.md GIT_GUIDE.md settings.gradle build.gradle gradle gradlew gradlew.bat
git commit -m "chore: 프로젝트 기본 구조 추가"

# GitHub 저장소 만들면서 연결하고 push (gh CLI)
gh repo create web-study --private --source=. --remote=origin --push
#   웹에서 만들었다면:  git remote add origin https://github.com/<아이디>/web-study.git
#                       git push -u origin main
```

> 💡 `git add .` 는 편하지만 의도하지 않은 파일(비밀번호, 빌드 산출물)이 섞일 수 있어요.
> 처음에는 `git status` 로 항상 확인하는 습관을 들이세요. 이 프로젝트의 `.gitignore` 가 `build/`, `.gradle/`, `.idea/` 를 막아 줍니다.

## 3. 권장 작업 흐름 (레슨 2 부터)

레슨 하나 = 브랜치 하나 = PR 하나.

```bash
git switch main && git pull                 # 최신 main 에서 시작
git switch -c lesson02-di                   # 새 브랜치 만들고 이동

# ... 문제 풀기 ...

git status
git diff                                    # 내가 뭘 바꿨나 확인
git add lesson02-di
git commit -m "feat(lesson02): Greeter 빈 등록 및 GreetingService 구현"
git push -u origin lesson02-di              # 처음 push 할 때만 -u

gh pr create --fill                         # PR 만들기 (또는 GitHub 웹에서)
gh pr merge --merge --delete-branch         # 직접 리뷰/확인 후 머지 (혼자 연습이라 셀프 머지)
git switch main && git pull                 # 머지된 main 가져오기
```

### 커밋 메시지 규칙 (가볍게)

```
<타입>(범위): 한 줄 요약

타입: feat(기능) fix(버그) docs(문서) test(테스트) refactor(구조개선) chore(잡일)
예)   feat(lesson05): 전역 예외 처리기 추가
      fix(lesson03): divide 에서 0 나누기 400 처리
```

- 커밋은 "하나의 의미 있는 변화" 단위로 작게. 테스트가 통과하는 시점에 커밋하면 이상적입니다.

## 4. 자주 쓰는 명령 치트시트

| 하고 싶은 일 | 명령 |
|--------------|------|
| 상태 보기 | `git status` / `git status -s` |
| 변경 내용 보기 | `git diff` (아직 add 전) / `git diff --staged` (add 후) |
| 히스토리 보기 | `git log --oneline --graph --all` |
| 파일 변경 취소(커밋 전) | `git restore <파일>` |
| add 취소 | `git restore --staged <파일>` |
| 직전 커밋 메시지 수정 | `git commit --amend` |
| 커밋을 "취소하는 새 커밋" | `git revert <커밋>` |
| 임시 보관 | `git stash` → `git stash pop` |
| 브랜치 목록 | `git branch -a` |
| 브랜치 삭제 | `git branch -d <이름>` |
| 원격 정보 | `git remote -v` |

## 5. 레슨별 Git 연습 로드맵

| 강 | 연습 주제 | 핵심 명령 |
|----|-----------|-----------|
| 1 | 저장소 만들고 첫 push | `init`, `add`, `commit`, `remote`, `push` |
| 2 | 브랜치 만들고 병합 | `switch -c`, `merge`, `branch -d` |
| 3 | Pull Request 워크플로 | `gh pr create`, `gh pr merge` |
| 4 | 변경 확인과 되돌리기(커밋 전) | `diff`, `restore`, `log` |
| 5 | 작업 임시 보관 | `stash`, `stash pop` |
| 6 | 커밋 고치기 | `commit --amend`, `reset --soft` |
| 7 | 공개된 커밋 안전하게 취소 | `revert` |
| 8 | 충돌(conflict) 해결 | `merge` 충돌 → 수동 해결 |
| 9 | 커밋 정리 | `rebase -i` (squash), `reflog` |
| 10 | 릴리스 | `tag`, `gh release create`, Issue 연결 |

## 6. 막혔을 때

- 겁먹지 말고 먼저 `git status` — 지금 상태와 다음에 할 수 있는 명령을 알려줍니다.
- **커밋한 것은 거의 항상 복구 가능**합니다. `git reflog` 에 이동 기록이 남아 있어요.
- 위험한 명령: `git reset --hard`, `git push --force`, `git clean -fd` — 커밋하지 않은 작업이나 원격 히스토리를 지울 수 있으니, 연습할 때는 먼저 브랜치를 하나 더 따 두고 실행하세요.
