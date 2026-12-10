package com.study.lesson10;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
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
		return TodoResponse.from(todoRepository.save(new Todo(request.title(), request.description())));
	}

	@Transactional(readOnly = true)
	public TodoResponse findById(Long id) {
		return TodoResponse.from(getTodo(id));
	}

	@Transactional(readOnly = true)
	public PageResponse<TodoResponse> findAll(Boolean done, int page, int size) {
		PageRequest pageable = PageRequest.of(page, size, Sort.by("id"));
		Page<Todo> result = done == null ? todoRepository.findAll(pageable) : todoRepository.findByDone(done, pageable);
		return PageResponse.from(result.map(TodoResponse::from));
	}

	@Transactional
	public TodoResponse update(Long id, TodoRequest request) {
		Todo todo = getTodo(id);
		if (todoRepository.existsByTitleAndIdNot(request.title(), id)) {
			throw new DuplicateTitleException(request.title());
		}
		todo.update(request.title(), request.description());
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
