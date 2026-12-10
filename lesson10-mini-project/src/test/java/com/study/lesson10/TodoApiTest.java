package com.study.lesson10;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
import org.springframework.test.web.servlet.ResultActions;

/**
 * 인수 테스트(블랙박스): 어떤 클래스를 만들었는지는 상관없이 HTTP 계약만 검증합니다.
 * 요구사항은 이 폴더의 SPEC 을 확인하세요: lesson10-mini-project/README.md
 */
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TodoApiTest {

	@Autowired
	MockMvc mockMvc;

	private ResultActions postTodo(String title, String description) throws Exception {
		return mockMvc.perform(post("/api/todos")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"title\":\"" + title + "\",\"description\":\"" + description + "\"}"));
	}

	private long createTodo(String title) throws Exception {
		String body = postTodo(title, "desc").andReturn().getResponse().getContentAsString();
		return ((Number) JsonPath.read(body, "$.id")).longValue();
	}

	@Test
	void 생성() throws Exception {
		postTodo("공부하기", "스프링 부트")
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.title").value("공부하기"))
				.andExpect(jsonPath("$.description").value("스프링 부트"))
				.andExpect(jsonPath("$.done").value(false));
	}

	@Test
	void 제목이_비어_있으면_400() throws Exception {
		postTodo("", "desc")
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.title").exists());
	}

	@Test
	void 제목이_중복이면_409() throws Exception {
		postTodo("same", "1").andExpect(status().isCreated());
		postTodo("same", "2")
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").exists());
	}

	@Test
	void 단건_조회와_404() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(get("/api/todos/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("A"));
		mockMvc.perform(get("/api/todos/999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").exists());
	}

	@Test
	void 수정() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(put("/api/todos/" + id)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"A2\",\"description\":\"new\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("A2"))
				.andExpect(jsonPath("$.description").value("new"));
	}

	@Test
	void 없는_todo_수정은_404() throws Exception {
		mockMvc.perform(put("/api/todos/999")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"x\",\"description\":\"y\"}"))
				.andExpect(status().isNotFound());
	}

	@Test
	void 완료_처리() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(patch("/api/todos/" + id + "/done"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.done").value(true));
		mockMvc.perform(get("/api/todos/" + id))
				.andExpect(jsonPath("$.done").value(true));
	}

	@Test
	void 없는_todo_완료는_404() throws Exception {
		mockMvc.perform(patch("/api/todos/999/done")).andExpect(status().isNotFound());
	}

	@Test
	void 삭제() throws Exception {
		long id = createTodo("A");
		mockMvc.perform(delete("/api/todos/" + id)).andExpect(status().isNoContent());
		mockMvc.perform(get("/api/todos/" + id)).andExpect(status().isNotFound());
		mockMvc.perform(delete("/api/todos/" + id)).andExpect(status().isNotFound());
	}

	@Test
	void 페이징_조회() throws Exception {
		createTodo("t1");
		createTodo("t2");
		createTodo("t3");

		mockMvc.perform(get("/api/todos").param("page", "0").param("size", "2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content", hasSize(2)))
				.andExpect(jsonPath("$.content[0].title").value("t1"))
				.andExpect(jsonPath("$.content[1].title").value("t2"))
				.andExpect(jsonPath("$.page").value(0))
				.andExpect(jsonPath("$.size").value(2))
				.andExpect(jsonPath("$.totalElements").value(3))
				.andExpect(jsonPath("$.totalPages").value(2));

		mockMvc.perform(get("/api/todos").param("page", "1").param("size", "2"))
				.andExpect(jsonPath("$.content", hasSize(1)))
				.andExpect(jsonPath("$.content[0].title").value("t3"));
	}

	@Test
	void 페이징_기본값은_page0_size10() throws Exception {
		createTodo("t1");
		mockMvc.perform(get("/api/todos"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.page").value(0))
				.andExpect(jsonPath("$.size").value(10))
				.andExpect(jsonPath("$.totalElements").value(1));
	}

	@Test
	void 완료_여부로_필터링() throws Exception {
		long first = createTodo("t1");
		createTodo("t2");
		createTodo("t3");
		mockMvc.perform(patch("/api/todos/" + first + "/done")).andExpect(status().isOk());

		mockMvc.perform(get("/api/todos").param("done", "true"))
				.andExpect(jsonPath("$.totalElements").value(1))
				.andExpect(jsonPath("$.content[0].title").value("t1"));
		mockMvc.perform(get("/api/todos").param("done", "false"))
				.andExpect(jsonPath("$.totalElements").value(2));
		mockMvc.perform(get("/api/todos"))
				.andExpect(jsonPath("$.totalElements").value(3));
	}
}
