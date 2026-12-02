package com.library.lms.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDTO {
    private Integer reviewId;
    private Integer userId;
    private String userName;
    private Integer bookId;
    private String bookTitle;
    private Integer rating;
    private String comment;
    private LocalDate reviewDate;
}