package com.bookstore.controller;

import com.bookstore.dto.BookDto;
import com.bookstore.dto.BookSearchParametersDto;
import com.bookstore.dto.CreateBookRequestDto;
import com.bookstore.dto.UpdateBookRequestDto;
import com.bookstore.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Books", description = "API for managing books in the bookstore")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @GetMapping
    @Operation(
            summary = "Get all books",
            description = "Returns a paginated list of books")
    public Page<BookDto> getAll(@ParameterObject
                                @PageableDefault(sort = "id") Pageable pageable) {
        return bookService.findAll(pageable);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a book by ID",
            description = "Returns a book with the specified ID."
    )
    public BookDto getBookById(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a book",
            description = "Creates a new book using the provided book details.")
    public BookDto createBook(@RequestBody @Valid CreateBookRequestDto createBookRequestDto) {
        return bookService.save(createBookRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a book",
            description = "Deletes a book with the specified ID.")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a book",
            description = "Replaces the book data with the provided values.")
    public BookDto updateBook(@PathVariable Long id,
                              @RequestBody @Valid UpdateBookRequestDto updateBookRequestDto) {
        return bookService.updateBook(id, updateBookRequestDto);
    }

    @GetMapping("/search")
    @Operation(
            summary = "Search books",
            description = """
                    Searches for books using one or more criteria:
                    - titles: case-insensitive partial matching;
                    - authors: case-insensitive partial matching;
                    - isbns: exact matching;
                    - prices: minimum and maximum price range.
                    """
    )
    public Page<BookDto> search(
            @ParameterObject @Valid BookSearchParametersDto searchParameters,
            @ParameterObject
            @PageableDefault(sort = "id") Pageable pageable) {
        return bookService.search(searchParameters, pageable);
    }
}
