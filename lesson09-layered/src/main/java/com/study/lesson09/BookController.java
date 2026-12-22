package com.study.lesson09;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO: BookService 에 위임하는 REST API 를 완성하세요. (컨트롤러에는 로직을 두지 않습니다)
 *
 *   POST   /books        -> 201 + BookResponse   (본문: BookRequest)
 *   GET    /books        -> 200 + 목록
 *   GET    /books/{id}   -> 200 + BookResponse   (없으면 404: 예외 처리기가 처리)
 *   PUT    /books/{id}   -> 200 + BookResponse
 *   DELETE /books/{id}   -> 204
 */
@RestController
@RequestMapping("/books")
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping
	public ResponseEntity<BookResponse> create(@RequestBody BookRequest request){
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(request));
	}

	@GetMapping
	public List<BookResponse> findAll(){
		return bookService.findAll();
	}

	@GetMapping("/{id}")
	public BookResponse findOne(@PathVariable Long id) {
		return bookService.findById(id);
	}

	@PutMapping("/{id}")
	public BookResponse update(@PathVariable Long id, @RequestBody BookRequest request){
		return bookService.update(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		bookService.delete(id);
		return ResponseEntity.noContent().build();
	}

}
