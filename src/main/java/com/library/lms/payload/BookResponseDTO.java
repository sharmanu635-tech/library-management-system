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
public class BookResponseDTO {
    private Integer bookId;
    private String title;
    private String author;
    private String isbn;
    private CategoryEnums category;
    private Integer totalCopies;
    private Integer availableCopies;
}