package com.study.lesson09;

/** 요청 DTO: 클라이언트가 보내는 데이터. 엔티티를 직접 받지 않는 것이 좋습니다. */
public record BookRequest(String title, String author, int price) {
}
