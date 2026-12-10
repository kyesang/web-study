package com.study.lesson07;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

// @DataJpaTest: JPA 관련 빈만 띄우고, 각 테스트를 트랜잭션 안에서 실행한 뒤 롤백합니다.
@DataJpaTest
class BookRepositoryTest {

	@Autowired
	BookRepository bookRepository;

	@Autowired
	EntityManager em;

	@Test
	void 저장하면_id가_발급된다() {
		Book saved = bookRepository.save(new Book("스프링 입문", "김영한", 30000));

		assertThat(saved.getId()).isNotNull();
	}

	@Test
	void id로_조회() {
		Book saved = bookRepository.save(new Book("스프링 입문", "김영한", 30000));
		em.flush();
		em.clear(); // 1차 캐시를 비워서 진짜로 DB 에서 다시 읽게 합니다.

		Book found = bookRepository.findById(saved.getId()).orElseThrow();

		assertThat(found.getTitle()).isEqualTo("스프링 입문");
		assertThat(found.getAuthor()).isEqualTo("김영한");
		assertThat(found.getPrice()).isEqualTo(30000);
	}

	@Test
	void 전체_조회와_개수() {
		bookRepository.save(new Book("A", "a", 1000));
		bookRepository.save(new Book("B", "b", 2000));

		assertThat(bookRepository.findAll()).hasSize(2);
		assertThat(bookRepository.count()).isEqualTo(2);
	}

	@Test
	void 삭제() {
		Book saved = bookRepository.save(new Book("A", "a", 1000));

		bookRepository.deleteById(saved.getId());

		assertThat(bookRepository.findById(saved.getId())).isEmpty();
	}

	@Test
	void 변경감지_save를_호출하지_않아도_수정이_반영된다() {
		Book saved = bookRepository.save(new Book("A", "a", 1000));
		em.flush();
		em.clear();

		Book managed = bookRepository.findById(saved.getId()).orElseThrow();
		managed.changePrice(5000); // save 호출 없음!
		em.flush();
		em.clear();

		assertThat(bookRepository.findById(saved.getId()).orElseThrow().getPrice()).isEqualTo(5000);
	}
}
