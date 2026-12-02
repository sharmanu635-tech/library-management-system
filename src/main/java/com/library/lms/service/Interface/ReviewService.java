package com.library.lms.service.Interface;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.ReviewRequestDTO;
import com.library.lms.payload.ReviewResponseDTO;

import java.util.List;

public interface ReviewService {
    ReviewResponseDTO addReview(ReviewRequestDTO requestDTO) throws LibraryException;
    List<ReviewResponseDTO> getReviewsByBook(Integer bookId);
    void deleteReview(Integer reviewId, Integer requesterId) throws LibraryException;
}