package com.library.lms.mapper;

import com.library.lms.entity.ReviewEntity;
import com.library.lms.payload.ReviewResponseDTO;

public class ReviewMapper {

    private ReviewMapper() {
    }

    public static ReviewResponseDTO toResponse(ReviewEntity review) {
        return ReviewResponseDTO.builder()
                .reviewId(review.getReviewId())
                .userId(review.getUser().getUserId())
                .userName(review.getUser().getName())
                .bookId(review.getBook().getBookId())
                .bookTitle(review.getBook().getTitle())
                .rating(review.getRating())
                .comment(review.getComment())
                .reviewDate(review.getReviewDate())
                .build();
    }
}