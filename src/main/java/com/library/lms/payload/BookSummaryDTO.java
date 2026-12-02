package com.library.lms.payload;

import com.library.lms.enums.CategoryEnums;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookSummaryDTO {
    private Integer bookId;
    private String title;
    private String author;
    private CategoryEnums category;
    private Integer availableCopies;
}