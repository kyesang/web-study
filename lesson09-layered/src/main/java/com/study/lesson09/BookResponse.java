package com.study.lesson09;

/** 응답 DTO: 클라이언트에게 내보내는 데이터. */
public record BookResponse(Long id, String title, String author, int price) {

	public static BookResponse from(Book book) {
		return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getPrice());
	}
}
