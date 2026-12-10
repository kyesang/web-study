package com.study.lesson09;

public class BookNotFoundException extends RuntimeException {

	public BookNotFoundException(Long id) {
		super("Book not found: " + id);
	}
}
