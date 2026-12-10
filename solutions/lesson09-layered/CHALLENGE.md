# 9강 도전 문제 답

> 코드: [challenge/src/main](challenge/src/main/java/com/study/lesson09), 테스트: [ChallengeTest](challenge/src/test/java/com/study/lesson09/ChallengeTest.java), 수정된 [BookApiTest](challenge/src/test/java/com/study/lesson09/BookApiTest.java) (통과 확인)

challenge 의 파일들은 정답(`solutions/.../src/main`)의 `BookService`, `BookController` 와 뼈대의 `GlobalExceptionHandler`, `BookRepository`, `BookRequest` 를 **확장한 버전**입니다. 적용하려면 같은 이름의 파일을 교체하고 `BookPageResponse` 를 추가하세요.

## 1. 저자 검색 `GET /books?author=김`
```java
// Repository
List<Book> findByAuthor(String author);

// Controller: 파라미터가 없으면 전체, 있으면 검색
@GetMapping
public List<BookResponse> findAll(@RequestParam(required = false) String author) {
    return author == null ? bookService.findAll() : bookService.findByAuthor(author);
}
```

## 2. 검증 적용 + "서비스 검사와 역할이 겹치는데?"
```java
public record BookRequest(@NotBlank String title, @NotBlank String author, @PositiveOrZero int price) {}
// 컨트롤러: create/update 의 @RequestBody 앞에 @Valid
```
핸들러에는 5강처럼 `MethodArgumentNotValidException` → `400 {"errors":{...}}` 를 추가합니다.

**두 검사는 역할이 다릅니다. 둘 다 있는 것이 맞습니다.**

| | 컨트롤러 검증 (`@Valid`) | 서비스 검사 (`price < 0` 예외) |
|-|--------------------------|-------------------------------|
| 지키는 것 | **입력 형식** (비었나, 형식이 맞나) | **업무 규칙** (이 값은 시스템에서 허용되지 않는다) |
| 보호 범위 | HTTP 요청으로 들어오는 경우만 | HTTP 든 배치든 다른 서비스 호출이든 **모든 진입점** |
| 실패 시 | 400 + 필드별 오류 | 업무 예외 |

- HTTP 요청은 컨트롤러 검증에서 먼저 걸러지므로 서비스의 검사에는 도달하지 않습니다. 그래서 **API 의 음수 가격 응답이 `{"message":...}` 에서 `{"errors":{"price":...}}` 로 바뀝니다.** challenge 의 `BookApiTest` 는 그 기대값을 바꾼 버전입니다.
- 그래도 서비스 검사를 지우면 안 됩니다. `createAll` 의 롤백 테스트처럼 서비스를 **직접** 호출하는 경로는 컨트롤러 검증을 거치지 않기 때문입니다. 서비스는 "누가 호출하든" 자신의 규칙을 스스로 지켜야 합니다.
- 규칙이 두 군데 있는 게 싫다면 "금액은 0 이상" 같은 도메인 규칙을 `Book` 엔티티(또는 값 객체)의 생성자에서 보장하는 설계도 있습니다.

## 3. 페이징
```java
// Service (JpaRepository 가 findAll(Pageable) 을 기본 제공)
public BookPageResponse findPage(int page, int size) {
    return BookPageResponse.from(
            bookRepository.findAll(PageRequest.of(page, size, Sort.by("id"))).map(BookResponse::from));
}

// Controller
@GetMapping("/page")
public BookPageResponse findPage(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) { ... }
```
- `Page` 를 그대로 반환하지 않고 `BookPageResponse` 로 감싼 이유: Spring Data 는 `PageImpl` 을 JSON 으로 직접 직렬화하는 것을 **안정적인 API 형식으로 보장하지 않으므로**(경고 로그가 나옵니다), 우리가 정한 형식(`content/page/size/totalElements/totalPages`)으로 응답합니다. 10강의 `PageResponse` 와 같은 아이디어입니다.
- `@Transactional(readOnly = true)` 를 붙였습니다. `map` 변환이 트랜잭션 안에서 일어나야 LAZY 연관이 있어도 안전합니다.
