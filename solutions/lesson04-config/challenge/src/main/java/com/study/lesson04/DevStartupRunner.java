package com.study.lesson04;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

// dev 프로파일일 때만 빈으로 등록된다. 앱 시작 직후 run() 이 실행된다.
@Component
@Profile("dev")
public class DevStartupRunner implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(DevStartupRunner.class);

	private final StudyProperties properties;

	public DevStartupRunner(StudyProperties properties) {
		this.properties = properties;
	}

	@Override
	public void run(String... args) {
		log.info("★ dev 프로파일로 실행 중입니다. name={}, tags={}", properties.name(), properties.tags());
	}
}
