package com.study.lesson04;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

class ConfigTest {

	@Nested
	@SpringBootTest
	@AutoConfigureMockMvc
	class 기본_프로파일 {

		@Autowired
		MockMvc mockMvc;

		@Autowired
		StudyProperties properties;

		@Test
		void 설정이_객체에_바인딩된다() {
			assertThat(properties.name()).isEqualTo("web-study");
			assertThat(properties.maxItems()).isEqualTo(5);
		}

		@Test
		void info() throws Exception {
			mockMvc.perform(get("/info"))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.name").value("web-study"))
					.andExpect(jsonPath("$.maxItems").value(5));
		}

		@Test
		void greeting_기본값() throws Exception {
			mockMvc.perform(get("/greeting"))
					.andExpect(status().isOk())
					.andExpect(content().string("안녕하세요"));
		}
	}

	@Nested
	@SpringBootTest
	@AutoConfigureMockMvc
	@ActiveProfiles("dev")
	class dev_프로파일 {

		@Autowired
		MockMvc mockMvc;

		@Test
		void dev_설정이_기본_설정을_덮어쓴다() throws Exception {
			mockMvc.perform(get("/info"))
					.andExpect(jsonPath("$.name").value("dev-study"))
					.andExpect(jsonPath("$.maxItems").value(5)); // dev 에 없는 값은 기본 설정 유지
		}

		@Test
		void dev_greeting() throws Exception {
			mockMvc.perform(get("/greeting"))
					.andExpect(content().string("Hi, dev"));
		}
	}
}
