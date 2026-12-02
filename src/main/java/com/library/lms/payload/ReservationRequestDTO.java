package com.library.lms.payload;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class ReservationRequestDTO {

    @NotNull(message = "userId is required")
    @Positive(message = "userId must be a positive number")
    private Integer userId;

    @NotNull(message = "bookId is required")
    @Positive(message = "bookId must be a positive number")
    private Integer bookId;
}