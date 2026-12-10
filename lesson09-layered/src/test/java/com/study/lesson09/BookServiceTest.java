package com.study.lesson09;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// 주의: 이 테스트에는 @Transactional 이 없습니다. 서비스의 트랜잭션 동작을 "진짜로" 확인하기 위해서입니다.
@SpringBootTest
class BookServiceTest {

	@Autowired
	BookService bookService;

	@Autowired
	BookRepository bookRepository;

	@AfterEach
	void cleanUp() {
		bookRepository.deleteAll();
	}

	@Test
	void 생성() {
		BookResponse response = bookService.create(new BookRequest("스프링", "김", 10000));

		assertThat(response.id()).isNotNull();
		assertThat(response.title()).isEqualTo("스프링");
		assertThat(bookRepository.count()).isEqualTo(1);
	}

	@Test
	void 음수_가격은_거부() {
		assertThatThrownBy(() -> bookService.create(new BookRequest("x", "y", -1)))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessage("price must be >= 0");
	}

	@Test
	void 전체_조회() {
		bookService.create(new BookRequest("A", "a", 1000));
		bookService.create(new BookRequest("B", "b", 2000));

		assertThat(bookService.findAll()).extracting(BookResponse::title).containsExactlyInAnyOrder("A", "B");
	}

	@Test
	void 단건_조회_없으면_예외() {
		assertThatThrownBy(() -> bookService.findById(999L))
				.isInstanceOf(BookNotFoundException.class)
				.hasMessage("Book not found: 999");
	}

	@Test
	void 수정은_변경감지로_반영된다() {
		Long id = bookService.create(new BookRequest("A", "a", 1000)).id();

		BookResponse updated = bookService.update(id, new BookRequest("A2", "a2", 2000));

		assertThat(updated.title()).isEqualTo("A2");
		Book saved = bookRepository.findById(id).orElseThrow();
		assertThat(saved.getTitle()).isEqualTo("A2");
		assertThat(saved.getPrice()).isEqualTo(2000);
	}

	@Test
	void 없는_책_수정은_예외() {
		assertThatThrownBy(() -> bookService.update(999L, new BookRequest("x", "y", 1)))
				.isInstanceOf(BookNotFoundException.class);
	}

	@Test
	void 삭제() {
		Long id = bookService.create(new BookRequest("A", "a", 1000)).id();

		bookService.delete(id);

		assertThat(bookRepository.count()).isZero();
	}

	@Test
	void 없는_책_삭제는_예외() {
		assertThatThrownBy(() -> bookService.delete(999L)).isInstanceOf(BookNotFoundException.class);
	}

	@Test
	void createAll_성공하면_전부_저장() {
		List<BookResponse> result = bookService.createAll(List.of(
				new BookRequest("A", "a", 1000),
				new BookRequest("B", "b", 2000)));

		assertThat(result).hasSize(2);
		assertThat(bookRepository.count()).isEqualTo(2);
	}

	@Test
	void createAll_하나라도_실패하면_전부_롤백() {
		assertThatThrownBy(() -> bookService.createAll(List.of(
				new BookRequest("OK", "a", 1000),      // 이건 정상
				new BookRequest("BAD", "b", -500))))   // 여기서 예외!
				.isInstanceOf(IllegalArgumentException.class);

		// 첫 번째 책도 저장되지 않아야 합니다. (@Transactional 이 없으면 1권이 남습니다)
		assertThat(bookRepository.count()).isZero();
	}
}
