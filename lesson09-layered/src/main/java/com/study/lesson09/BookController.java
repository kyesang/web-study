package com.study.lesson09;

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

}
