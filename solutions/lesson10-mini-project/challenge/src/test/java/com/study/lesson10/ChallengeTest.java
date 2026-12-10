package com.study.lesson10;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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

	private void create(String json) throws Exception {
		mockMvc.perform(post("/api/todos").contentType(MediaType.APPLICATION_JSON).content(json))
				.andExpect(status().isCreated());
	}

	@Test
	void 제목_검색_대소문자_무시() throws Exception {
		create("{\"title\":\"Git 공부\"}");
		create("{\"title\":\"git 심화\"}");
		create("{\"title\":\"운동\"}");

		mockMvc.perform(get("/api/todos").param("keyword", "GIT"))
				.andExpect(jsonPath("$.totalElements").value(2))
				.andExpect(jsonPath("$.content[0].title").value("Git 공부"));
	}

	@Test
	void 검색과_완료_필터를_함께() throws Exception {
		create("{\"title\":\"git A\"}");
		create("{\"title\":\"git B\"}");
		mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch("/api/todos/1/done"));

		mockMvc.perform(get("/api/todos").param("keyword", "git").param("done", "true"))
				.andExpect(jsonPath("$.totalElements").value(1))
				.andExpect(jsonPath("$.content[0].title").value("git A"));
	}

	@Test
	void 우선순위_기본값은_MEDIUM_이고_지정할_수_있다() throws Exception {
		create("{\"title\":\"A\"}");
		create("{\"title\":\"B\",\"priority\":\"HIGH\"}");

		mockMvc.perform(get("/api/todos/1")).andExpect(jsonPath("$.priority").value("MEDIUM"));
		mockMvc.perform(get("/api/todos/2")).andExpect(jsonPath("$.priority").value("HIGH"));
	}

	@Test
	void 마감일_순_정렬_마감일_없는_것은_맨_뒤() throws Exception {
		create("{\"title\":\"no-date\"}");
		create("{\"title\":\"late\",\"dueDate\":\"2030-12-31\"}");
		create("{\"title\":\"soon\",\"dueDate\":\"2030-01-01\"}");

		mockMvc.perform(get("/api/todos").param("sort", "dueDate"))
				.andExpect(jsonPath("$.content[0].title").value("soon"))
				.andExpect(jsonPath("$.content[1].title").value("late"))
				.andExpect(jsonPath("$.content[2].title").value("no-date"))
				.andExpect(jsonPath("$.content[0].dueDate").value("2030-01-01"));
	}

	@Test
	void 허용되지_않은_정렬_값은_무시하고_id순() throws Exception {
		create("{\"title\":\"A\"}");
		create("{\"title\":\"B\"}");

		mockMvc.perform(get("/api/todos").param("sort", "password"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content", hasSize(2)))
				.andExpect(jsonPath("$.content[0].title").value("A"));
	}
}
