package com.study.lesson04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;

class ChallengeTest {

	@Nested
	@SpringBootTest
	class 기본_프로파일 {

		@Autowired
		StudyProperties properties;

		@Autowired
		ApplicationContext context;

		@Test
		void tags_바인딩() {
			assertThat(properties.tags()).containsExactly("java", "spring", "git");
		}

		@Test
		void dev_러너는_등록되지_않는다() {
			assertThat(context.containsBean("devStartupRunner")).isFalse();
		}
	}

	@Nested
	@SpringBootTest
	@ActiveProfiles("dev")
	class dev_프로파일 {

		@Autowired
		ApplicationContext context;

		@Test
		void dev_러너가_등록된다() {
			assertThat(context.containsBean("devStartupRunner")).isTrue();
		}
	}
}
