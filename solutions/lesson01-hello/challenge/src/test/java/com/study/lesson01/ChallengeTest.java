package com.study.lesson01;

import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ChallengeTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void time() throws Exception {
		mockMvc.perform(get("/time"))
				.andExpect(status().isOk())
				.andExpect(content().string(not(emptyString())));
	}

	@Test
	void lang_ko() throws Exception {
		mockMvc.perform(get("/hello").param("lang", "ko"))
				.andExpect(content().string("안녕하세요, Spring Boot!"));
	}

	@Test
	void lang_en_이거나_생략() throws Exception {
		mockMvc.perform(get("/hello").param("lang", "en"))
				.andExpect(content().string("Hello, Spring Boot!"));
		mockMvc.perform(get("/hello"))
				.andExpect(content().string("Hello, Spring Boot!"));
	}
}
