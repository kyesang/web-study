package com.study.lesson10;

public class DuplicateTitleException extends RuntimeException {

	public DuplicateTitleException(String title) {
		super("Title already exists: " + title);
	}
}
