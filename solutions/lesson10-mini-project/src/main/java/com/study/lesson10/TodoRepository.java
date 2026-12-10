package com.study.lesson10;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

	boolean existsByTitle(String title);

	boolean existsByTitleAndIdNot(String title, Long id);

	Page<Todo> findByDone(boolean done, Pageable pageable);
}
