package com.study.lesson05;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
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
class ChallengeTest {

	@Autowired
	MockMvc mockMvc;

	private org.springframework.test.web.servlet.ResultActions signup(String json) throws Exception {
		return mockMvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON).content(json));
	}

	@Test
	void 한국어_메시지() throws Exception {
		signup("{\"name\":\"\",\"email\":\"x\",\"age\":1}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.email").value("이메일 형식이 올바르지 않습니다"))
				.andExpect(jsonPath("$.errors.age").value("만 14세 이상만 가입할 수 있습니다"))
				.andExpect(jsonPath("$.errors.name").exists());
	}

	@Test
	void 이름_길이_제한() throws Exception {
		signup("{\"name\":\"a\",\"email\":\"kim@test.com\",\"age\":20}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.name").value("이름은 2~10자여야 합니다"));
		signup("{\"name\":\"가나다라마바사아자차카\",\"email\":\"kim@test.com\",\"age\":20}")
				.andExpect(status().isBadRequest());
	}

	@Test
	void 경로변수_타입이_틀리면_400() throws Exception {
		mockMvc.perform(get("/users/abc")).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").exists());
	}

	@Test
	void 깨진_JSON은_400() throws Exception {
		signup("{not json").andExpect(status().isBadRequest());
	}

	@Test
	void 없는_경로는_500_이_아니라_404() throws Exception {
		mockMvc.perform(get("/no-such-path")).andExpect(status().isNotFound());
	}

	@Test
	void 허용_안_된_메서드는_405() throws Exception {
		mockMvc.perform(get("/users")).andExpect(status().isMethodNotAllowed());
	}

	@Test
	void 예상_못_한_예외는_500_과_고정_메시지_상세는_숨긴다() throws Exception {
		mockMvc.perform(get("/boom"))
				.andExpect(status().isInternalServerError())
				.andExpect(jsonPath("$.message").value("Internal error"))
				.andExpect(content().string(not(containsString("hunter2"))));
	}
}
