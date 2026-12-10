package com.study.lesson10;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Todo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String title;

	private String description;

	private boolean done;

	protected Todo() {
	}

	public Todo(String title, String description) {
		this.title = title;
		this.description = description;
	}

	public void update(String title, String description) {
		this.title = title;
		this.description = description;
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
}
