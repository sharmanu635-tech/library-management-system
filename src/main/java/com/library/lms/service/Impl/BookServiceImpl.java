package com.library.lms.service.Impl;

import com.library.lms.entity.BookEntity;
import com.library.lms.enums.CategoryEnums;
import com.library.lms.enums.RecordStatusEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.mapper.BookMapper;
import com.library.lms.payload.BookRequestDTO;
import com.library.lms.payload.BookResponseDTO;
import com.library.lms.payload.BookSummaryDTO;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.RecordRepository;
import com.library.lms.service.Interface.BookService;
import com.library.lms.util.GenericExceptions;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final RecordRepository recordRepository;

    @Override
    @Transactional
    public BookResponseDTO addBook(BookRequestDTO requestDTO) throws LibraryException {
        if (bookRepository.existsByIsbn(requestDTO.getIsbn())) {
            throw GenericExceptions.isbnAlreadyExists(requestDTO.getIsbn());
        }

        BookEntity book = BookEntity.builder()
                .title(null)
                .author(requestDTO.getAuthor())
                .isbn(requestDTO.getIsbn())
                .category(requestDTO.getCategory())
                .totalCopies(requestDTO.getTotalCopies())
                .build();

        BookEntity saved = bookRepository.save(book);
        return BookMapper.toResponse(saved, saved.getTotalCopies());
    }

    @Override
    public BookResponseDTO getBookById(Integer bookId) throws LibraryException {
        BookEntity book = findBookOrThrow(bookId);
        return BookMapper.toResponse(book, computeAvailableCopies(book));
    }

    @Override
    public Page<BookSummaryDTO> getAllBooks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findAll(pageable)
                .map(book -> BookMapper.toSummary(book, computeAvailableCopies(book)));
    }

    @Override
    public Page<BookSummaryDTO> searchByTitle(String title, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(book -> BookMapper.toSummary(book, computeAvailableCopies(book)));
    }

    @Override
    public Page<BookSummaryDTO> searchByCategory(CategoryEnums category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findByCategory(category, pageable)
                .map(book -> BookMapper.toSummary(book, computeAvailableCopies(book)));
    }

    @Override
    @Transactional
    public BookResponseDTO updateBook(Integer bookId, BookRequestDTO requestDTO) throws LibraryException {
        BookEntity book = findBookOrThrow(bookId);

        if (!book.getIsbn().equalsIgnoreCase(requestDTO.getIsbn())
                && bookRepository.existsByIsbn(requestDTO.getIsbn())) {
            throw GenericExceptions.isbnAlreadyExists(requestDTO.getIsbn());
        }

        int borrowedCopies = computeBorrowedCopies(book);
        if (requestDTO.getTotalCopies() < borrowedCopies) {
            throw GenericExceptions.invalidTotalCopiesUpdate(borrowedCopies);
        }

        book.setTitle(requestDTO.getTitle());
        book.setAuthor(requestDTO.getAuthor());
        book.setIsbn(requestDTO.getIsbn());
        book.setCategory(requestDTO.getCategory());
        book.setTotalCopies(requestDTO.getTotalCopies());

        BookEntity updated = bookRepository.save(book);
        return BookMapper.toResponse(updated, updated.getTotalCopies() - borrowedCopies);
    }

    @Override
    @Transactional
    public void deleteBook(Integer bookId) throws LibraryException {
        BookEntity book = findBookOrThrow(bookId);

        if (computeBorrowedCopies(book) > 0) {
            throw GenericExceptions.cannotDeleteBookWithActiveLoans(bookId);
        }

        bookRepository.delete(book);
    }

    private BookEntity findBookOrThrow(Integer bookId) throws LibraryException {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> GenericExceptions.bookNotFound(bookId));
    }

    private int computeBorrowedCopies(BookEntity book) {
        return (int) recordRepository.countByBookBookIdAndStatus(book.getBookId(), RecordStatusEnums.BORROWED);
    }

    private int computeAvailableCopies(BookEntity book) {
        return book.getTotalCopies() - computeBorrowedCopies(book);
    }
}