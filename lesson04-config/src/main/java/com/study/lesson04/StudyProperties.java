package com.study.lesson04;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.yml 의 "study.*" 설정을 타입 안전하게 묶어 받는 클래스입니다.
 *
 * TODO 1. @ConfigurationProperties(prefix = "study") 를 붙이세요.
 * TODO 2. Lesson04Application 에 @ConfigurationPropertiesScan 을 붙여 이 클래스를 빈으로 등록하세요.
 *
 * 참고: study.max-items (kebab-case) 는 자바의 maxItems (camelCase) 와 자동으로 연결됩니다.
 */

@ConfigurationProperties(prefix = "study")
public record StudyProperties(String name, int maxItems) {
}
