# 1강 문제

## 문제 1. Hello 엔드포인트 (필수)
[HelloController.java](src/main/java/com/study/lesson01/HelloController.java) 의 TODO 를 구현하세요.

| 요청 | 응답 본문 |
|------|-----------|
| `GET /hello` | `Hello, Spring Boot!` |
| `GET /hello/{name}` | `Hello, {name}!` |

```bash
./gradlew :lesson01-hello:test
```

## 문제 2. 직접 띄워 보기
1. `./gradlew :lesson01-hello:bootRun` 으로 서버를 실행하고 브라우저에서 `http://localhost:8080/hello` 를 열어 보세요.
2. `application.properties` 에 `server.port=9090` 을 추가하고 다시 실행해 보세요. 이제 9090 에서만 응답하나요?
3. 콘솔 로그에서 "Tomcat started on port" 와 "Started Lesson01Application" 줄을 찾아보세요.

## 문제 3. 도전 (테스트 없음)
- `GET /time` 을 만들어 현재 시각(`LocalDateTime.now()`)을 문자열로 응답해 보세요.
- `GET /hello?lang=ko` 처럼 쿼리 파라미터를 받아 `안녕하세요` / `Hello` 로 바꿔 보세요. (다음 3강에서 `@RequestParam` 을 자세히 배웁니다)

---

## 🌱 Git 연습: 저장소 만들고 첫 push
이 레슨에서 처음으로 이 폴더를 Git 저장소로 만듭니다. 자세한 설명은 [GIT_GUIDE.md](../GIT_GUIDE.md) 2번.

```bash
cd ~/Projects/web-study
git init
git status                      # 1) 어떤 파일들이 보이나요? build/, .gradle/ 이 안 보이는 이유는? (.gitignore)

# 프로젝트 뼈대 먼저 커밋
git add .gitignore README.md GIT_GUIDE.md settings.gradle build.gradle gradle gradlew gradlew.bat
git commit -m "chore: 프로젝트 기본 구조 추가"

# 1강 작업 커밋
git add lesson01-hello
git commit -m "feat(lesson01): Hello 엔드포인트 구현"

# 나머지 레슨 폴더도 일단 커밋해 두기 (아직 풀지 않은 문제 상태 그대로)
git add .
git commit -m "chore: 2~10강 문제 뼈대 추가"

# GitHub 에 올리기
gh repo create web-study --private --source=. --remote=origin --push
```

**확인 체크리스트**
- [ ] `git log --oneline` 에 커밋 3개가 보인다
- [ ] GitHub 저장소 페이지에서 파일들이 보인다
- [ ] `build/` 폴더가 GitHub 에 올라가 있지 *않다*
