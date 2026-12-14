package com.bookstore.dto;

import java.math.BigDecimal;
import lombok.Builder;

@Builder
public record CreateBookRequestDto(
        String title,
        String author,
        String isbn,
        BigDecimal price,
        String description,
        String coverImage
) {
}
