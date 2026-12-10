package com.study.lesson10;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

	boolean existsByTitle(String title);

	boolean existsByTitleAndIdNot(String title, Long id);

	Page<Todo> findByDone(boolean done, Pageable pageable);

	// 도전: 제목 검색 (대소문자 무시). done 필터와 조합하는 경우까지 2개.
	Page<Todo> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);

	Page<Todo> findByDoneAndTitleContainingIgnoreCase(boolean done, String keyword, Pageable pageable);
}
