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

/**
 * 메모리(Map)에 저장하는 Todo REST API 를 완성하세요.
 *
 * | 메서드  | 경로         | 설명          | 성공 응답                       | 실패 응답     |
 * |--------|--------------|--------------|--------------------------------|--------------|
 * | POST   | /todos       | 생성          | 201 + Todo(JSON) + Location 헤더 |              |
 * | GET    | /todos       | 전체 목록      | 200 + Todo 배열                  |              |
 * | GET    | /todos/{id}  | 단건 조회      | 200 + Todo                       | 404          |
 * | PUT    | /todos/{id}  | 전체 수정      | 200 + 수정된 Todo                | 404          |
 * | DELETE | /todos/{id}  | 삭제          | 204 (본문 없음)                   | 404          |
 *
 * 힌트: ResponseEntity.created(uri), ResponseEntity.notFound().build(), ResponseEntity.noContent().build()
 *       URI 만들기: ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri()
 */
@RestController
@RequestMapping("/todos")
public class TodoController {

	private final Map<Long, Todo> store = new ConcurrentHashMap<>();
	private final AtomicLong sequence = new AtomicLong();

	// TODO: 위 표의 5개 엔드포인트를 구현하세요. (새 id 는 sequence.incrementAndGet() 으로 발급)
		@PostMapping
	public ResponseEntity<Todo> create(@RequestBody TodoRequest request){
		Todo todo = new Todo(sequence.incrementAndGet(), request.title(), request.done());
		store.put(todo.id(), todo);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(todo.id()).toUri();
		return ResponseEntity.created(location).body(todo);
	}

	@GetMapping
	public List<Todo> findAll(){
		return new ArrayList<>(store.values());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Todo> findOne(@PathVariable Long id){
		Todo todo = store.get(id);
		return todo == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(todo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody TodoRequest request){
		if (!store.containsKey(id)) return ResponseEntity.notFound().build();
		Todo updated = new Todo(id, request.title(), request.done());
		store.put(id, updated);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		return store.remove(id) == null ? ResponseEntity.notFound().build() : ResponseEntity.noContent().build();
	}
}
