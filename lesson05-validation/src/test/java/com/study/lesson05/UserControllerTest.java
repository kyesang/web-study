package com.study.lesson05;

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
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

	@Autowired
	MockMvc mockMvc;

	private ResultActions signup(String json) throws Exception {
		return mockMvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON).content(json));
	}

	@Test
	void 정상_가입은_201() throws Exception {
		signup("{\"name\":\"kim\",\"email\":\"kim@test.com\",\"age\":20}")
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("kim"));
	}

	@Test
	void 이름이_비어_있으면_400() throws Exception {
		signup("{\"name\":\"\",\"email\":\"kim@test.com\",\"age\":20}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.name").exists());
	}

	@Test
	void 이메일_형식이_틀리면_400() throws Exception {
		signup("{\"name\":\"kim\",\"email\":\"not-an-email\",\"age\":20}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.email").exists());
	}

	@Test
	void 나이가_14세_미만이면_400() throws Exception {
		signup("{\"name\":\"kim\",\"email\":\"kim@test.com\",\"age\":10}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.age").exists());
	}

	@Test
	void 여러_필드가_틀리면_에러도_여러_개() throws Exception {
		signup("{\"name\":\"\",\"email\":\"bad\",\"age\":1}")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.name").exists())
				.andExpect(jsonPath("$.errors.email").exists())
				.andExpect(jsonPath("$.errors.age").exists());
	}

	@Test
	void 존재하는_사용자_조회() throws Exception {
		mockMvc.perform(get("/users/1"))
				.andExpect(status().isOk())
				.andExpect(content().string("kim"));
	}

	@Test
	void 없는_사용자는_404와_메시지() throws Exception {
		mockMvc.perform(get("/users/99"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("User not found: 99"));
	}
}
