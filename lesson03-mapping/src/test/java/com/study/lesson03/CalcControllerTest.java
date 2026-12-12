package com.study.lesson03;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


@SpringBootTest
@AutoConfigureMockMvc
class CalcControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void add() throws Exception {
		mockMvc.perform(get("/calc/add").param("a", "1").param("b", "2"))
				.andExpect(status().isOk())
				.andExpect(content().string("3"));
	}

	@Test
	void power() throws Exception {
		mockMvc.perform(get("/calc/power").param("base", "2").param("exp", "3"))
				.andExpect(status().isOk())
				.andExpect(content().string("8"));
	}

	@Test
	void power_exp_기본값은_2() throws Exception {
		mockMvc.perform(get("/calc/power").param("base", "5"))
				.andExpect(status().isOk())
				.andExpect(content().string("25"));
	}

	@Test
	void multiply() throws Exception {
		mockMvc.perform(post("/calc/multiply")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"a\":3,\"b\":4}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.result").value(12));
	}

	@Test
	void divide() throws Exception {
		mockMvc.perform(get("/calc/divide").param("a", "10").param("b", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.result").value(5));
	}

	@Test
	void divide_0으로_나누면_400() throws Exception {
		mockMvc.perform(get("/calc/divide").param("a", "10").param("b", "0"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void 헤더_읽기() throws Exception {
		mockMvc.perform(get("/calc/hello").header("X-Name", "Kim"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hi, Kim"));
	}
}
