
package com.Book.BookPlatform.controller;

import com.Book.BookPlatform.dto.BookRequest;
import com.Book.BookPlatform.dto.BookResponse;
import com.Book.BookPlatform.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
@Validated
@Tag(name = "Book Management", description = "Book CRUD and search APIs")
public class BookController {

    private final BookService bookService;

    @PostMapping
    @Operation(summary = "Add a new book")
    public ResponseEntity<BookResponse> addBook(
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookService.addBook(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID")
    public ResponseEntity<BookResponse> getBook(
            @PathVariable @Min(1) Long id) {

        return ResponseEntity.ok(bookService.getBook(id));
    }

    @GetMapping
    @Operation(summary = "Get all books with pagination")
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {

        validatePageSize(size);

        return ResponseEntity.ok(
                bookService.getAllBooks(page, size)
        );
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update existing book")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable @Min(1) Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(
                bookService.updateBook(id, request)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete book by ID")
    public ResponseEntity<Void> deleteBook(
            @PathVariable @Min(1) Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search books by keyword and category")
    public ResponseEntity<Page<BookResponse>> searchBooks(

            @Parameter(description = "Search by book title or author")
            @RequestParam(required = false) String keyword,

            @Parameter(description = "Filter by book category")
            @RequestParam(required = false) String category,

            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {

        validatePageSize(size);

        return ResponseEntity.ok(
                bookService.searchBooks(keyword, category, page, size)
        );
    }

    private void validatePageSize(int size) {
        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100"
            );
        }
    }
}
