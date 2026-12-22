package com.study.lesson09;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 비즈니스 로직 계층. 컨트롤러는 HTTP 만, 서비스는 업무 규칙만, 리포지토리는 DB 접근만 담당합니다.
 *
 * TODO 1. create       : BookRequest -> Book 저장 -> BookResponse.
 *                        price 가 음수면 IllegalArgumentException("price must be >= 0")
 * TODO 2. findAll      : 전체 조회 (읽기 전용 트랜잭션: @Transactional(readOnly = true))
 * TODO 3. findById     : 없으면 BookNotFoundException(id)
 * TODO 4. update       : 조회 -> book.update(...)  (save 호출 없이 변경 감지로 반영!) 없으면 BookNotFoundException
 * TODO 5. delete       : 없으면 BookNotFoundException, 있으면 삭제
 * TODO 6. createAll    : 여러 권을 한 번에 등록. 하나라도 실패하면 "전부 취소(롤백)" 되어야 함 -> @Transactional
 *
 * 참고: org.springframework.transaction.annotation.Transactional 을 사용하세요.
 *       RuntimeException 이 던져지면 트랜잭션은 롤백됩니다.
 */
@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public BookResponse create(BookRequest request) {
		if (request.price() < 0) {
			throw new IllegalArgumentException("price must be >= 0");
		}
		Book saved = bookRepository.save(new Book(request.title(), request.author(), request. price()));
		return BookResponse.from(saved);
	}

	@Transactional(readOnly = true)
	public List<BookResponse> findAll() {
		return bookRepository.findAll().stream().map(BookResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public BookResponse findById(Long id) {
		return BookResponse.from(getBook(id));
	}

	@Transactional
	public BookResponse update(Long id, BookRequest request) {
		Book book = getBook(id);
		book.update(request.title(), request.author(), request.price());
		return BookResponse.from(book);
	}

	public void delete(Long id) {
		bookRepository.delete(getBook(id));
	}

	@Transactional
	public List<BookResponse> createAll(List<BookRequest> requests) {
		return requests.stream().map(this::create).toList();
	}

	private Book getBook(Long id){
		return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
	}
}
