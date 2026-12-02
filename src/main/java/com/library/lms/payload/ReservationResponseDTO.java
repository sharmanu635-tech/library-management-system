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
public class ReservationResponseDTO {
    private Integer reservationId;
    private Integer userId;
    private String userName;
    private Integer bookId;
    private String bookTitle;
    private LocalDate reservationDate;
    private String status;
}