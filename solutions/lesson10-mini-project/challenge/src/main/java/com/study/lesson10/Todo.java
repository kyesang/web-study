package com.study.lesson10;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Todo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String title;

	private String description;

	private boolean done;

	// 마감일: 없을 수 있다(null)
	private LocalDate dueDate;

	// enum 은 반드시 STRING 으로! 기본값(ORDINAL)은 숫자로 저장돼서 enum 순서를 바꾸면 데이터가 깨진다.
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Priority priority = Priority.MEDIUM;

	protected Todo() {
	}

	public Todo(String title, String description, LocalDate dueDate, Priority priority) {
		this.title = title;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority == null ? Priority.MEDIUM : priority;
	}

	public void update(String title, String description, LocalDate dueDate, Priority priority) {
		this.title = title;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority == null ? Priority.MEDIUM : priority;
	}

	public void markDone() {
		this.done = true;
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public boolean isDone() {
		return done;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public Priority getPriority() {
		return priority;
	}
}
