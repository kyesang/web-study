package com.study.lesson10;

import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/** dev 프로파일일 때만 시작 시 샘플 데이터 3건을 넣는다. (이미 데이터가 있으면 건너뜀) */
@Component
@Profile("dev")
public class DevDataLoader implements CommandLineRunner {

	private final TodoRepository todoRepository;

	public DevDataLoader(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	@Override
	public void run(String... args) {
		if (todoRepository.count() > 0) {
			return;
		}
		todoRepository.save(new Todo("Git 공부", "브랜치와 PR", LocalDate.now().plusDays(3), Priority.HIGH));
		todoRepository.save(new Todo("스프링 복습", "JPA 쿼리", LocalDate.now().plusDays(7), Priority.MEDIUM));
		todoRepository.save(new Todo("운동", "30분 걷기", null, Priority.LOW));
	}
}
