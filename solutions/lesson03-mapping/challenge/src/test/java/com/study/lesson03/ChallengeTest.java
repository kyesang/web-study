package com.study.lesson03;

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
	void 필수_파라미터를_빼먹으면_400() throws Exception {
		mockMvc.perform(get("/calc/add").param("b", "2")).andExpect(status().isBadRequest());
	}

	@Test
	void 타입이_안_맞아도_400() throws Exception {
		mockMvc.perform(get("/calc/add").param("a", "abc").param("b", "2")).andExpect(status().isBadRequest());
	}

	@Test
	void sum() throws Exception {
		mockMvc.perform(get("/calc/sum").param("numbers", "1,2,3,4"))
				.andExpect(status().isOk())
				.andExpect(content().string("10"));
	}

	@Test
	void echo() throws Exception {
		mockMvc.perform(get("/calc/echo").header("User-Agent", "my-agent/1.0"))
				.andExpect(content().string("my-agent/1.0"));
	}
}
