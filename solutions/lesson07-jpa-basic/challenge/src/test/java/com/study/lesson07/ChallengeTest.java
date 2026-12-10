package com.study.lesson07;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
class ChallengeTest {

	@Autowired
	BookRepository bookRepository;

	@Autowired
	EntityManager em;

	@Test
	void 출간일_저장과_조회() {
		Book saved = bookRepository.save(new Book("A", "a", 1000, LocalDate.of(2024, 5, 1)));
		em.flush();
		em.clear();

		assertThat(bookRepository.findById(saved.getId()).orElseThrow().getPublishedDate())
				.isEqualTo(LocalDate.of(2024, 5, 1));
	}

	// 실험 1: title 이 not null 인데 null 을 저장하면?
	@Test
	void title_이_null_이면_예외() {
		assertThatThrownBy(() -> bookRepository.saveAndFlush(new Book(null, "a", 1)))
				.isInstanceOf(DataIntegrityViolationException.class);
	}
}
