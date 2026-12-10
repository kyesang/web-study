package com.study.lesson10;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TodoService {

	private final TodoRepository todoRepository;

	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	@Transactional
	public TodoResponse create(TodoRequest request) {
		if (todoRepository.existsByTitle(request.title())) {
			throw new DuplicateTitleException(request.title());
		}
		Todo todo = new Todo(request.title(), request.description(), request.dueDate(), request.priority());
		return TodoResponse.from(todoRepository.save(todo));
	}

	@Transactional(readOnly = true)
	public TodoResponse findById(Long id) {
		return TodoResponse.from(getTodo(id));
	}

	@Transactional(readOnly = true)
	public PageResponse<TodoResponse> findAll(Boolean done, String keyword, String sort, int page, int size) {
		Pageable pageable = PageRequest.of(page, size, toSort(sort));
		boolean hasKeyword = keyword != null && !keyword.isBlank();

		Page<Todo> result;
		if (hasKeyword && done != null) {
			result = todoRepository.findByDoneAndTitleContainingIgnoreCase(done, keyword, pageable);
		} else if (hasKeyword) {
			result = todoRepository.findByTitleContainingIgnoreCase(keyword, pageable);
		} else if (done != null) {
			result = todoRepository.findByDone(done, pageable);
		} else {
			result = todoRepository.findAll(pageable);
		}
		return PageResponse.from(result.map(TodoResponse::from));
	}

	// 정렬 기준은 허용 목록(whitelist)만 받는다. 사용자가 보낸 문자열을 그대로 Sort.by() 에 넘기지 않는다.
	private Sort toSort(String sort) {
		if ("dueDate".equals(sort)) {
			return Sort.by(Sort.Order.asc("dueDate").nullsLast(), Sort.Order.asc("id"));
		}
		return Sort.by("id");
	}

	@Transactional
	public TodoResponse update(Long id, TodoRequest request) {
		Todo todo = getTodo(id);
		if (todoRepository.existsByTitleAndIdNot(request.title(), id)) {
			throw new DuplicateTitleException(request.title());
		}
		todo.update(request.title(), request.description(), request.dueDate(), request.priority());
		return TodoResponse.from(todo);
	}

	@Transactional
	public TodoResponse markDone(Long id) {
		Todo todo = getTodo(id);
		todo.markDone();
		return TodoResponse.from(todo);
	}

	@Transactional
	public void delete(Long id) {
		todoRepository.delete(getTodo(id));
	}

	private Todo getTodo(Long id) {
		return todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
	}
}
