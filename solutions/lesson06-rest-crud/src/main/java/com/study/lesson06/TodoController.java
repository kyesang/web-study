package com.study.lesson06;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/todos")
public class TodoController {

	private final Map<Long, Todo> store = new ConcurrentHashMap<>();
	private final AtomicLong sequence = new AtomicLong();

	@PostMapping
	public ResponseEntity<Todo> create(@RequestBody TodoRequest request) {
		Todo todo = new Todo(sequence.incrementAndGet(), request.title(), request.done());
		store.put(todo.id(), todo);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}").buildAndExpand(todo.id()).toUri();
		return ResponseEntity.created(location).body(todo);
	}

	@GetMapping
	public List<Todo> findAll() {
		return new ArrayList<>(store.values());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Todo> findOne(@PathVariable Long id) {
		Todo todo = store.get(id);
		return todo == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(todo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody TodoRequest request) {
		if (!store.containsKey(id)) {
			return ResponseEntity.notFound().build();
		}
		Todo updated = new Todo(id, request.title(), request.done());
		store.put(id, updated);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		return store.remove(id) == null ? ResponseEntity.notFound().build() : ResponseEntity.noContent().build();
	}
}
