package com.study.lesson10;

import jakarta.validation.constraints.NotBlank;

public record TodoRequest(@NotBlank String title, String description) {
}
