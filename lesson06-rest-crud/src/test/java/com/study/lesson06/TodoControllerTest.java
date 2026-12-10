package com.study.lesson06;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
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
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD) // 테스트마다 저장소 초기화
class TodoControllerTest {

	@Autowired
	MockMvc mockMvc;

	/** Todo 를 하나 만들고 생성된 id 를 돌려주는 도우미 */
	private long createTodo(String title) throws Exception {
		String body = mockMvc.perform(post("/todos")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"" + title + "\",\"done\":false}"))
				.andReturn().getResponse().getContentAsString();
		return ((Number) JsonPath.read(body, "$.id")).longValue();
	}

	@Test
	void 생성하면_201과_Location_헤더() throws Exception {
		mockMvc.perform(post("/todos")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"공부하기\",\"done\":false}"))
				.andExpect(status().isCreated())
				.andExpect(header().string("Location", containsString("/todos/")))
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.title").value("공부하기"))
				.andExpect(jsonPath("$.done").value(false));
	}

	@Test
	void 목록_조회() throws Exception {
		createTodo("A");
		createTodo("B");
		mockMvc.perform(get("/todos"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)));
	}

	@Test
	void 단건_조회() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(get("/todos/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("A"));
	}

	@Test
	void 없는_id_조회는_404() throws Exception {
		mockMvc.perform(get("/todos/999")).andExpect(status().isNotFound());
	}

	@Test
	void 수정() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(put("/todos/" + id)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"A2\",\"done\":true}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(id))
				.andExpect(jsonPath("$.title").value("A2"))
				.andExpect(jsonPath("$.done").value(true));

		mockMvc.perform(get("/todos/" + id))
				.andExpect(jsonPath("$.title").value("A2"));
	}

	@Test
	void 없는_id_수정은_404() throws Exception {
		mockMvc.perform(put("/todos/999")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"x\",\"done\":true}"))
				.andExpect(status().isNotFound());
	}

	@Test
	void 삭제하면_204_이후_조회는_404() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(delete("/todos/" + id)).andExpect(status().isNoContent());
		mockMvc.perform(get("/todos/" + id)).andExpect(status().isNotFound());
	}

	@Test
	void 없는_id_삭제는_404() throws Exception {
		mockMvc.perform(delete("/todos/999")).andExpect(status().isNotFound());
	}
}
