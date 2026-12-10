package com.study.lesson09;

import java.util.List;
import org.springframework.data.domain.Page;

/** Page 를 그대로 JSON 으로 내보내지 않고(구조가 불안정) 우리가 정한 형식으로 감싼다. */
public record BookPageResponse(List<BookResponse> content, int page, int size, long totalElements, int totalPages) {

	public static BookPageResponse from(Page<BookResponse> page) {
		return new BookPageResponse(page.getContent(), page.getNumber(), page.getSize(),
				page.getTotalElements(), page.getTotalPages());
	}
}
