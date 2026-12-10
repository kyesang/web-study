package com.study.lesson09;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BookApiTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	BookRepository bookRepository;

	@AfterEach
	void cleanUp() {
		bookRepository.deleteAll();
	}

	private long createBook(String title) throws Exception {
		String body = mockMvc.perform(post("/books")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"" + title + "\",\"author\":\"a\",\"price\":1000}"))
				.andReturn().getResponse().getContentAsString();
		return ((Number) JsonPath.read(body, "$.id")).longValue();
	}

	@Test
	void 생성은_201() throws Exception {
		mockMvc.perform(post("/books")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"스프링\",\"author\":\"김\",\"price\":10000}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.title").value("스프링"));
	}

	@Test
	void 음수_가격은_400() throws Exception {
		mockMvc.perform(post("/books")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"x\",\"author\":\"y\",\"price\":-1}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("price must be >= 0"));
	}

	@Test
	void 목록() throws Exception {
		createBook("A");
		createBook("B");
		mockMvc.perform(get("/books"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)));
	}

	@Test
	void 단건_조회와_404() throws Exception {
		long id = createBook("A");
		mockMvc.perform(get("/books/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("A"));
		mockMvc.perform(get("/books/999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Book not found: 999"));
	}

	@Test
	void 수정() throws Exception {
		long id = createBook("A");
		mockMvc.perform(put("/books/" + id)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"title\":\"A2\",\"author\":\"b\",\"price\":3000}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("A2"))
				.andExpect(jsonPath("$.price").value(3000));
	}

	@Test
	void 삭제는_204() throws Exception {
		long id = createBook("A");
		mockMvc.perform(delete("/books/" + id)).andExpect(status().isNoContent());
		mockMvc.perform(get("/books/" + id)).andExpect(status().isNotFound());
	}
}
