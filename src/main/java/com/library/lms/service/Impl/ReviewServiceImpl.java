package com.library.lms.service.Impl;

import com.library.lms.entity.BookEntity;
import com.library.lms.entity.ReviewEntity;
import com.library.lms.entity.UserEntity;
import com.library.lms.enums.RecordStatusEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.mapper.ReviewMapper;
import com.library.lms.payload.ReviewRequestDTO;
import com.library.lms.payload.ReviewResponseDTO;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.RecordRepository;
import com.library.lms.repository.ReviewRepository;
import com.library.lms.repository.UserRepository;
import com.library.lms.service.Interface.ReviewService;
import com.library.lms.util.GenericExceptions;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final RecordRepository recordRepository;

    @Override
    @Transactional
    public ReviewResponseDTO addReview(ReviewRequestDTO requestDTO) throws LibraryException {
        UserEntity user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> GenericExceptions.userNotFound(requestDTO.getUserId()));

        BookEntity book = bookRepository.findById(requestDTO.getBookId())
                .orElseThrow(() -> GenericExceptions.bookNotFound(requestDTO.getBookId()));

        boolean hasReturnedBook = recordRepository.existsByUserUserIdAndBookBookIdAndStatus(
                user.getUserId(), book.getBookId(), RecordStatusEnums.RETURNED);
        if (!hasReturnedBook) {
            throw GenericExceptions.notEligibleToReview(user.getUserId(), book.getBookId());
        }

        boolean alreadyReviewed = reviewRepository.existsByUserUserIdAndBookBookId(user.getUserId(), book.getBookId());
        if (alreadyReviewed) {
            throw GenericExceptions.duplicateReview(user.getUserId(), book.getBookId());
        }

        ReviewEntity review = ReviewEntity.builder()
                .user(user)
                .book(book)
                .rating(requestDTO.getRating())
                .comment(requestDTO.getComment())
                .reviewDate(LocalDate.now())
                .build();

        ReviewEntity saved = reviewRepository.save(review);
        return ReviewMapper.toResponse(saved);
    }

    @Override
    public List<ReviewResponseDTO> getReviewsByBook(Integer bookId) {
        return reviewRepository.findByBookBookId(bookId).stream()
                .map(ReviewMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteReview(Integer reviewId, Integer requesterId) throws LibraryException {
        ReviewEntity review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> GenericExceptions.reviewNotFound(reviewId));

        if (!review.getUser().getUserId().equals(requesterId)) {
            throw GenericExceptions.unauthorizedAccess("You are not allowed to delete another user's review");
        }

        reviewRepository.delete(review);
    }
}