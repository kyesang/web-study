package com.study.lesson03;

/** POST /calc/multiply 의 요청 본문: {"a":3,"b":4} */
public record MultiplyRequest(int a, int b) {
}
