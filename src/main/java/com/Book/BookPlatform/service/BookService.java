package com.Book.BookPlatform.service;


import com.Book.BookPlatform.dto.BookRequest;
import com.Book.BookPlatform.dto.BookResponse;
import org.springframework.data.domain.Page;

public interface BookService {

    BookResponse addBook(BookRequest request);

    BookResponse getBook(Long id);

    Page<BookResponse> getAllBooks(int page, int size);

    BookResponse updateBook(Long id, BookRequest request);

    void deleteBook(Long id);

    Page<BookResponse> searchBooks(
            String keyword,
            String category,
            int page,
            int size
    );
}
