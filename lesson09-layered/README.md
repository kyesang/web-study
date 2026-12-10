# 9강. 계층 구조, DTO, 트랜잭션

## 학습 목표
- Controller – Service – Repository 계층의 역할을 구분한다.
- DTO 를 써서 엔티티를 API 밖으로 노출하지 않는다.
- `@Transactional` 로 여러 작업을 하나의 단위로 묶는다.

## 1. 계층형 아키텍처

```
HTTP 요청 → Controller → Service → Repository → DB
            (웹 계층)     (업무 규칙)   (데이터 접근)
```

| 계층 | 책임 | 하지 말아야 할 것 |
|------|------|------------------|
| **Controller** | 요청 파싱, 서비스 호출, 응답 변환 | 비즈니스 로직, 트랜잭션 |
| **Service** | 업무 규칙, 트랜잭션 경계, 여러 Repository 조합 | HTTP 개념(`ResponseEntity` 등) |
| **Repository** | DB 읽기/쓰기 | 업무 규칙 |

효과: 각 계층을 **독립적으로 테스트·교체**할 수 있고, 변경의 영향 범위가 작아집니다.

## 2. DTO (Data Transfer Object)
엔티티를 그대로 API 요청/응답에 쓰면 문제가 생깁니다.

- 응답에 내보내면 안 되는 필드(비밀번호 등)가 노출될 수 있음
- 엔티티 변경이 API 스펙 변경으로 번짐
- 양방향 연관관계에서 JSON 직렬화 무한루프, LAZY 로딩 예외

```java
public record BookRequest(String title, String author, int price) {}      // 요청용

public record BookResponse(Long id, String title, String author, int price) {   // 응답용
    public static BookResponse from(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getPrice());
    }
}
```
컨트롤러/서비스 경계에서 `엔티티 ↔ DTO` 변환을 합니다.

## 3. 트랜잭션 `@Transactional` ★
트랜잭션 = "전부 성공하거나, 전부 실패(롤백)하는" 작업 단위.

```java
@Service
public class BookService {

    @Transactional
    public List<BookResponse> createAll(List<BookRequest> requests) {
        return requests.stream().map(this::create).toList();    // 중간에 예외 → 앞의 저장도 전부 롤백
    }

    @Transactional(readOnly = true)      // 조회 전용: 변경 감지 생략 등으로 가볍고 의도도 명확
    public List<BookResponse> findAll() { ... }
}
```

핵심 규칙
- 위치는 **Service** 메서드 (업무 단위 = 트랜잭션 단위)
- **RuntimeException**(및 Error)이 발생하면 롤백. 체크 예외(`IOException` 등)는 기본적으로 **롤백하지 않음**
- 트랜잭션 안에서 조회한 엔티티의 값을 바꾸면 **변경 감지**로 자동 UPDATE (7강) → `update()` 에서 `save()` 가 필요 없는 이유
- 스프링 프록시 방식이라 같은 클래스 안에서 `this.method()` 로 호출하면 그 메서드의 `@Transactional` 은 적용되지 않습니다. (`createAll` 이 `@Transactional` 이어야 하는 이유 — 바깥 메서드가 트랜잭션을 시작해야 안쪽 호출들이 같은 트랜잭션에 참여)
- `import org.springframework.transaction.annotation.Transactional` (jakarta 것도 있지만 스프링 것을 권장)

## 4. 이 레슨의 테스트 포인트
`BookServiceTest` 에는 `@Transactional` 이 **없습니다.** 테스트 클래스에 `@Transactional` 을 붙이면 모든 테스트가 하나의 큰 트랜잭션 + 롤백이 되어 서비스의 트랜잭션 동작을 검증할 수 없기 때문입니다. 그래서 각 테스트 후에 `deleteAll()` 로 직접 정리합니다.

`createAll_하나라도_실패하면_전부_롤백` 테스트는 `@Transactional` 을 빼먹으면 실패합니다. 직접 지웠다 붙였다 하면서 차이를 확인해 보세요.

## 5. 예외 설계
- 서비스는 의미 있는 예외(`BookNotFoundException`)를 던진다
- `GlobalExceptionHandler`(5강)가 HTTP 상태로 변환한다 → 이 레슨에는 이미 만들어져 있음

## 핵심 정리
- Controller 는 얇게, 업무 규칙과 트랜잭션은 Service 에
- 엔티티는 API 밖으로 내보내지 않고 DTO 를 사용
- 롤백은 RuntimeException, 읽기 전용은 `readOnly = true`

➡️ [EXERCISE.md](EXERCISE.md)
