package com.library.lms.mapper;

import com.library.lms.entity.ReservationEntity;
import com.library.lms.payload.ReservationResponseDTO;

public class ReservationMapper {

    private ReservationMapper() {
    }

    public static ReservationResponseDTO toResponse(ReservationEntity reservation) {
        return ReservationResponseDTO.builder()
                .reservationId(reservation.getReservationId())
                .userId(reservation.getUser().getUserId())
                .userName(reservation.getUser().getName())
                .bookId(reservation.getBook().getBookId())
                .bookTitle(reservation.getBook().getTitle())
                .reservationDate(reservation.getReservationDate())
                .status(reservation.getStatus().name())
                .build();
    }
}