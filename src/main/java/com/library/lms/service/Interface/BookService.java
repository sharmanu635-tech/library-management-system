package com.library.lms.service.Interface;

import com.library.lms.enums.CategoryEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.payload.BookRequestDTO;
import com.library.lms.payload.BookResponseDTO;
import com.library.lms.payload.BookSummaryDTO;
import org.springframework.data.domain.Page;

public interface BookService {
    BookResponseDTO addBook(BookRequestDTO requestDTO) throws LibraryException;
    BookResponseDTO getBookById(Integer bookId) throws LibraryException;
    Page<BookSummaryDTO> getAllBooks(int page, int size);
    Page<BookSummaryDTO> searchByTitle(String title, int page, int size);
    Page<BookSummaryDTO> searchByCategory(CategoryEnums category, int page, int size);
    BookResponseDTO updateBook(Integer bookId, BookRequestDTO requestDTO) throws LibraryException;
    void deleteBook(Integer bookId) throws LibraryException;
}