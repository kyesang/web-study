package com.study.lesson10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("dev")
class DevProfileTest {

	@Autowired
	TodoRepository todoRepository;

	@Test
	void dev_에서는_샘플_데이터_3건이_들어있다() {
		assertThat(todoRepository.count()).isEqualTo(3);
	}
}
