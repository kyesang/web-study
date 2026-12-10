package com.study.lesson07;

import org.springframework.data.jpa.repository.JpaRepository;

/** 인터페이스만 선언하면 구현체는 스프링 데이터 JPA 가 만들어 줍니다. */
public interface BookRepository extends JpaRepository<Book, Long> {
}
