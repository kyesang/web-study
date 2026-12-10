package com.study.lesson10;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** 스프링도 DB 도 없이 서비스 로직만 검증하는 "순수 단위 테스트". 빠르고, 실패 원인이 한곳으로 좁혀진다. */
@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

	@Mock
	TodoRepository todoRepository;

	@InjectMocks
	TodoService todoService;

	@Test
	void 제목이_중복이면_저장하지_않고_예외() {
		when(todoRepository.existsByTitle("same")).thenReturn(true);

		assertThatThrownBy(() -> todoService.create(new TodoRequest("same", "d", null, null)))
				.isInstanceOf(DuplicateTitleException.class);

		verify(todoRepository, never()).save(any());
	}

	@Test
	void 없는_id_조회는_NotFound() {
		when(todoRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> todoService.findById(1L)).isInstanceOf(TodoNotFoundException.class);
	}

	@Test
	void 정상_생성은_priority_기본값_MEDIUM() {
		when(todoRepository.existsByTitle("new")).thenReturn(false);
		when(todoRepository.save(any(Todo.class))).thenAnswer(inv -> inv.getArgument(0));

		TodoResponse response = todoService.create(new TodoRequest("new", "d", null, null));

		assertThat(response.priority()).isEqualTo(Priority.MEDIUM);
		assertThat(response.done()).isFalse();
	}
}
