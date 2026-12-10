package com.study.lesson10;

public record TodoResponse(Long id, String title, String description, boolean done) {

	public static TodoResponse from(Todo todo) {
		return new TodoResponse(todo.getId(), todo.getTitle(), todo.getDescription(), todo.isDone());
	}
}
