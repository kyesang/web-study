package com.study.lesson07;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	private String author;

	private int price;

	// 도전: 필드 추가. 컬럼 published_date (date 타입) 가 자동으로 생긴다.
	private LocalDate publishedDate;

	protected Book() {
	}

	public Book(String title, String author, int price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public Book(String title, String author, int price, LocalDate publishedDate) {
		this(title, author, price);
		this.publishedDate = publishedDate;
	}

	public void changePrice(int price) {
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public int getPrice() {
		return price;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}
}
