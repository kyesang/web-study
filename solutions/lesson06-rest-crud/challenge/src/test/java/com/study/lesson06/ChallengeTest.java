package com.study.lesson06;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ChallengeTest {

	@Autowired
	MockMvc mockMvc;

	private long createTodo(String title) throws Exception {
		String body = mockMvc.perform(post("/todos").contentType(MediaType.APPLICATION_JSON)
				.content("{\"title\":\"" + title + "\",\"done\":false}")).andReturn().getResponse().getContentAsString();
		return ((Number) JsonPath.read(body, "$.id")).longValue();
	}

	@Test
	void patch_done() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(patch("/todos/" + id + "/done"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.done").value(true))
				.andExpect(jsonPath("$.title").value("A"));
		mockMvc.perform(patch("/todos/999/done")).andExpect(status().isNotFound());
	}

	@Test
	void done_필터() throws Exception {
		long first = createTodo("A");
		createTodo("B");
		mockMvc.perform(patch("/todos/" + first + "/done"));

		mockMvc.perform(get("/todos").param("done", "true")).andExpect(jsonPath("$", hasSize(1)));
		mockMvc.perform(get("/todos").param("done", "false")).andExpect(jsonPath("$", hasSize(1)));
		mockMvc.perform(get("/todos")).andExpect(jsonPath("$", hasSize(2)));
	}

	@Test
	void 제목이_비면_400() throws Exception {
		mockMvc.perform(post("/todos").contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"\",\"done\":false}"))
				.andExpect(status().isBadRequest());
	}
}
