
package com.Book.BookPlatform.service.impl;

import com.Book.BookPlatform.dto.BookRequest;
import com.Book.BookPlatform.dto.BookResponse;
import com.Book.BookPlatform.entity.Book;
import com.Book.BookPlatform.exception.ResourceNotFoundException;
import com.Book.BookPlatform.repository.BookRepository;
import com.Book.BookPlatform.service.BookService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPrice(),
                book.getStock(),
                book.getCreatedAt(),
                book.getUpdatedAt()
        );
    }

    private Book findBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: " + id
                        )
                );
    }

    @Override
    public BookResponse addBook(BookRequest request) {

        Book book = Book.builder()
                .title(request.title())
                .author(request.author())
                .category(request.category())
                .price(request.price())
                .stock(request.stock())
                .build();

        return toResponse(bookRepository.save(book));
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBook(Long id) {
        return toResponse(findBook(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getAllBooks(int page, int size) {

        Page<Book> books = bookRepository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").descending()
                )
        );

        return books.map(this::toResponse);
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {

        Book book = findBook(id);

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setCategory(request.category());
        book.setPrice(request.price());
        book.setStock(request.stock());

        return toResponse(bookRepository.save(book));
    }

    @Override
    public void deleteBook(Long id) {
        Book book = findBook(id);
        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> searchBooks(
            String keyword,
            String category,
            int page,
            int size) {

        Page<Book> books = bookRepository.searchBooks(
                keyword,
                category,
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").descending()
                )
        );

        return books.map(this::toResponse);
    }
}
