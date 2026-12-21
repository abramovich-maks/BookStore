package com.bookstore.dto;

import jakarta.validation.constraints.Size;

public record BookSearchParametersDto(
        String[] titles,
        String[] authors,
        String[] isbns,
        @Size(min = 2, max = 2)
        String[] prices
) {
}

