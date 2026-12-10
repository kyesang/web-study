package com.study.lesson02;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class GreetingTest {

	@Autowired
	ApplicationContext context;

	@Autowired
	MockMvc mockMvc;

	@Test
	void 한국어_인사() {
		assertThat(new KoreanGreeter().greet("Kim")).isEqualTo("안녕하세요, Kim님");
	}

	@Test
	void 영어_인사() {
		assertThat(new EnglishGreeter().greet("Kim")).isEqualTo("Hello, Kim");
	}

	@Test
	void 서비스는_주어진_Greeter_모두를_사용한다() {
		// 스프링 없이 직접 객체를 만들어 테스트 (생성자 주입의 장점!)
		GreetingService service = new GreetingService(List.of(new KoreanGreeter(), new EnglishGreeter()));
		assertThat(service.greetAll("Lee")).containsExactlyInAnyOrder("안녕하세요, Lee님", "Hello, Lee");
	}

	@Test
	void Greeter_구현체_2개가_빈으로_등록되어_있다() {
		assertThat(context.getBeansOfType(Greeter.class)).hasSize(2);
	}

	@Test
	void GreetingService_빈이_주입된다() {
		GreetingService service = context.getBean(GreetingService.class);
		assertThat(service.greetAll("Park")).hasSize(2);
	}

	@Test
	void 컨트롤러가_JSON_배열을_돌려준다() throws Exception {
		mockMvc.perform(get("/greetings/Kim"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", containsInAnyOrder("안녕하세요, Kim님", "Hello, Kim")));
	}
}
