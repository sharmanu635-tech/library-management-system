package com.library.lms.controller;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.LibraryResponse;
import com.library.lms.payload.ReviewRequestDTO;
import com.library.lms.payload.ReviewResponseDTO;
import com.library.lms.service.Interface.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<LibraryResponse<ReviewResponseDTO>> addReview(@Valid @RequestBody ReviewRequestDTO requestDTO) throws LibraryException {
        ReviewResponseDTO review = reviewService.addReview(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(LibraryResponse.successResponse("REVIEW_ADDED", review));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<LibraryResponse<List<ReviewResponseDTO>>> getReviewsByBook(@PathVariable Integer bookId) {
        return ResponseEntity.ok(LibraryResponse.successResponse("REVIEWS_BY_BOOK_FETCHED", reviewService.getReviewsByBook(bookId)));
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<LibraryResponse<Void>> deleteReview(@PathVariable Integer reviewId,
                                                              @RequestHeader("X-User-Id") Integer requesterId) throws LibraryException {
        reviewService.deleteReview(reviewId, requesterId);
        return ResponseEntity.ok(LibraryResponse.successResponse("REVIEW_DELETED", null));
    }
}