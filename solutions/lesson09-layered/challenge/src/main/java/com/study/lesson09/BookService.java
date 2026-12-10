package com.study.lesson09;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	@Transactional
	public BookResponse create(BookRequest request) {
		if (request.price() < 0) {
			throw new IllegalArgumentException("price must be >= 0");
		}
		Book saved = bookRepository.save(new Book(request.title(), request.author(), request.price()));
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
		book.update(request.title(), request.author(), request.price()); // 변경 감지: save 불필요
		return BookResponse.from(book);
	}

	@Transactional
	public void delete(Long id) {
		bookRepository.delete(getBook(id));
	}

	@Transactional
	public List<BookResponse> createAll(List<BookRequest> requests) {
		return requests.stream().map(this::create).toList();
	}

	// 도전: 저자로 검색
	@Transactional(readOnly = true)
	public List<BookResponse> findByAuthor(String author) {
		return bookRepository.findByAuthor(author).stream().map(BookResponse::from).toList();
	}

	// 도전: 페이징 (JpaRepository.findAll(Pageable) 은 기본 제공)
	@Transactional(readOnly = true)
	public BookPageResponse findPage(int page, int size) {
		return BookPageResponse.from(
				bookRepository.findAll(PageRequest.of(page, size, Sort.by("id"))).map(BookResponse::from));
	}

	private Book getBook(Long id) {
		return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
	}
}
