package com.study.lesson04;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

// 콤마로 구분된 값(java,spring,git)은 List<String> 으로 자동 변환된다.
@ConfigurationProperties(prefix = "study")
public record StudyProperties(String name, int maxItems, List<String> tags) {
}
