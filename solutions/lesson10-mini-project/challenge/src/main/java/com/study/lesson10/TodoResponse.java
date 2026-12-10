package com.study.lesson10;

import java.time.LocalDate;

public record TodoResponse(Long id, String title, String description, boolean done,
		LocalDate dueDate, Priority priority) {

	public static TodoResponse from(Todo todo) {
		return new TodoResponse(todo.getId(), todo.getTitle(), todo.getDescription(), todo.isDone(),
				todo.getDueDate(), todo.getPriority());
	}
}
