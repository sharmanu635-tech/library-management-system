package com.library.lms.mapper;

import com.library.lms.entity.BookEntity;
import com.library.lms.payload.BookResponseDTO;
import com.library.lms.payload.BookSummaryDTO;

public class BookMapper {

    private BookMapper() {
    }

    public static BookResponseDTO toResponse(BookEntity book, int availableCopies) {
        return BookResponseDTO.builder()
                .bookId(book.getBookId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .category(book.getCategory())
                .totalCopies(book.getTotalCopies())
                .availableCopies(availableCopies)
                .build();
    }

    public static BookSummaryDTO toSummary(BookEntity book, int availableCopies) {
        return BookSummaryDTO.builder()
                .bookId(book.getBookId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .category(book.getCategory())
                .availableCopies(availableCopies)
                .build();
    }
}