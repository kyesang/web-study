package com.study.lesson07;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * 책 엔티티.
 *
 * TODO 1. 클래스에 @Entity 를 붙이세요.            (jakarta.persistence.Entity)
 * TODO 2. id 필드에 @Id 와 @GeneratedValue(strategy = GenerationType.IDENTITY) 를 붙이세요.
 * TODO 3. (선택) title 에 @Column(nullable = false) 를 붙여 보세요.
 *
 * 참고: JPA 는 기본 생성자(protected 가능)가 반드시 필요합니다. 이미 만들어 두었습니다.
 */
@Entity
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	private String author;
	
	private int price;

	protected Book() {
	}

	public Book(String title, String author, int price) {
		this.title = title;
		this.author = author;
		this.price = price;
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
}
