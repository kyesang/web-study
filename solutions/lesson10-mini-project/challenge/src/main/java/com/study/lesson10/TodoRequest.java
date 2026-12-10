package com.study.lesson10;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

// dueDate, priority 는 선택 값: 안 보내면 null (priority 는 서버에서 MEDIUM 으로 채운다)
public record TodoRequest(@NotBlank String title, String description, LocalDate dueDate, Priority priority) {
}
