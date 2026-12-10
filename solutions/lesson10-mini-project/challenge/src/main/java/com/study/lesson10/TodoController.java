package com.study.lesson10;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}

	@PostMapping
	public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(todoService.create(request));
	}

	@GetMapping
	public PageResponse<TodoResponse> findAll(@RequestParam(required = false) Boolean done,
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) String sort,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return todoService.findAll(done, keyword, sort, page, size);
	}

	@GetMapping("/{id}")
	public TodoResponse findOne(@PathVariable Long id) {
		return todoService.findById(id);
	}

	@PutMapping("/{id}")
	public TodoResponse update(@PathVariable Long id, @Valid @RequestBody TodoRequest request) {
		return todoService.update(id, request);
	}

	@PatchMapping("/{id}/done")
	public TodoResponse done(@PathVariable Long id) {
		return todoService.markDone(id);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		todoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
