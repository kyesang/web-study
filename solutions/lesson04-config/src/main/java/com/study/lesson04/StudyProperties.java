package com.study.lesson04;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "study")
public record StudyProperties(String name, int maxItems) {
}
