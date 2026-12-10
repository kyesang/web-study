package com.study.lesson09;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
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

	@Autowired
	BookRepository bookRepository;

	@AfterEach
	void cleanUp() {
		bookRepository.deleteAll();
	}

	private void create(String title, String author) throws Exception {
		mockMvc.perform(post("/books").contentType(MediaType.APPLICATION_JSON)
				.content("{\"title\":\"" + title + "\",\"author\":\"" + author + "\",\"price\":1000}"));
	}

	@Test
	void 저자로_검색() throws Exception {
		create("A", "김");
		create("B", "이");
		create("C", "김");

		mockMvc.perform(get("/books").param("author", "김"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)));
		mockMvc.perform(get("/books")).andExpect(jsonPath("$", hasSize(3)));
	}

	@Test
	void 제목이_비면_400() throws Exception {
		mockMvc.perform(post("/books").contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"\",\"author\":\"a\",\"price\":1}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.errors.title").exists());
	}

	@Test
	void 페이징() throws Exception {
		create("A", "a");
		create("B", "a");
		create("C", "a");

		mockMvc.perform(get("/books/page").param("page", "0").param("size", "2"))
				.andExpect(jsonPath("$.content", hasSize(2)))
				.andExpect(jsonPath("$.totalElements").value(3))
				.andExpect(jsonPath("$.totalPages").value(2));
		mockMvc.perform(get("/books/page").param("page", "1").param("size", "2"))
				.andExpect(jsonPath("$.content", hasSize(1)));
	}
}
