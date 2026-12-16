package com.bookstore.service.impl;

import com.bookstore.dto.BookDto;
import com.bookstore.dto.CreateBookRequestDto;
import com.bookstore.dto.UpdateBookRequestDto;
import com.bookstore.exception.EntityNotFoundException;
import com.bookstore.mapper.BookMapper;
import com.bookstore.model.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.service.BookService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public BookDto save(final CreateBookRequestDto createBookRequestDto) {
        Book book = bookMapper.toModel(createBookRequestDto);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toDto(savedBook);
    }

    @Override
    public List<BookDto> findAll() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toDto)
                .toList();
    }

    @Override
    public BookDto findById(final Long id) {
        Book book = getBook(id);
        return bookMapper.toDto(book);
    }

    @Override
    public void deleteById(final Long id) {
        Book book = getBook(id);
        bookRepository.delete(book);
    }

    @Override
    @Transactional
    public BookDto updateBook(final Long id, final UpdateBookRequestDto updateBookRequestDto) {
        Book book = getBook(id);
        book.setTitle(updateBookRequestDto.title());
        book.setAuthor(updateBookRequestDto.author());
        book.setIsbn(updateBookRequestDto.isbn());
        book.setPrice(updateBookRequestDto.price());
        book.setDescription(updateBookRequestDto.description());
        book.setCoverImage(updateBookRequestDto.coverImage());
        return bookMapper.toDto(book);
    }

    private Book getBook(final Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Can't find book by id: " + id));
    }
}
