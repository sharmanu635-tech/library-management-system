package com.library.lms.controller;

import com.library.lms.enums.CategoryEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.payload.BookRequestDTO;
import com.library.lms.payload.BookResponseDTO;
import com.library.lms.payload.BookSummaryDTO;
import com.library.lms.payload.LibraryResponse;
import com.library.lms.service.Interface.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<LibraryResponse<BookResponseDTO>> addBook(@Valid @RequestBody BookRequestDTO requestDTO) throws LibraryException {
        BookResponseDTO book = bookService.addBook(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(LibraryResponse.successResponse("BOOK_ADDED", book));
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<LibraryResponse<BookResponseDTO>> getBookById(@PathVariable Integer bookId) throws LibraryException {
        BookResponseDTO book = bookService.getBookById(bookId);
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOK_FETCHED", book));
    }

    @GetMapping
    public ResponseEntity<LibraryResponse<Page<BookSummaryDTO>>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOKS_FETCHED", bookService.getAllBooks(page, size)));
    }

    @GetMapping("/search")
    public ResponseEntity<LibraryResponse<Page<BookSummaryDTO>>> searchByTitle(
            @RequestParam String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOKS_SEARCH_TITLE", bookService.searchByTitle(title, page, size)));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<LibraryResponse<Page<BookSummaryDTO>>> searchByCategory(
            @PathVariable CategoryEnums category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOKS_SEARCH_CATEGORY", bookService.searchByCategory(category, page, size)));
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<LibraryResponse<BookResponseDTO>> updateBook(@PathVariable Integer bookId,
                                                                       @Valid @RequestBody BookRequestDTO requestDTO) throws LibraryException {
        BookResponseDTO book = bookService.updateBook(bookId, requestDTO);
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOK_UPDATED", book));
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<LibraryResponse<Void>> deleteBook(@PathVariable Integer bookId) throws LibraryException {
        bookService.deleteBook(bookId);
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOK_DELETED", null));
    }
}