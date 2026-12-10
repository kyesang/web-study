package com.study.lesson06;

import jakarta.validation.constraints.NotBlank;

public record TodoRequest(@NotBlank String title, boolean done) {
}
