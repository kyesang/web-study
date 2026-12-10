package com.study.lesson09;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record BookRequest(
		@NotBlank String title,
		@NotBlank String author,
		@PositiveOrZero int price) {
}
