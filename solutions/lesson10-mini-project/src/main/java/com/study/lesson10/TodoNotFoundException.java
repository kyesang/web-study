package com.study.lesson10;

public class TodoNotFoundException extends RuntimeException {

	public TodoNotFoundException(Long id) {
		super("Todo not found: " + id);
	}
}
