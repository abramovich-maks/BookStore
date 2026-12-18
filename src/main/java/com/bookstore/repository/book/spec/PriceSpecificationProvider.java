package com.bookstore.repository.book.spec;

import com.bookstore.model.Book;
import com.bookstore.repository.SpecificationProvider;
import java.math.BigDecimal;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class PriceSpecificationProvider implements SpecificationProvider<Book> {

    @Override
    public String getKey() {
        return "price";
    }

    @Override
    public Specification<Book> getSpecification(String[] params) {
        try {
            BigDecimal minPrice = new BigDecimal(params[0]);
            BigDecimal maxPrice = new BigDecimal(params[1]);

            if (minPrice.compareTo(BigDecimal.ZERO) < 0
                    || maxPrice.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Prices cannot be negative");
            }
            if (minPrice.compareTo(maxPrice) > 0) {
                throw new IllegalArgumentException(
                        "Minimum price cannot be greater than maximum price");
            }
            return (root, query, criteriaBuilder) ->
                    criteriaBuilder.between(
                            root.get("price"),
                            minPrice,
                            maxPrice
                    );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Price values must be valid number", e);
        }
    }
}
