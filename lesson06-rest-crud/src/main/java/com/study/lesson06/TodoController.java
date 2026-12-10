package com.study.lesson06;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
