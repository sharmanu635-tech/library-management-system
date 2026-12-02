package com.library.lms.service.Interface;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.ReservationRequestDTO;
import com.library.lms.payload.ReservationResponseDTO;

import java.util.List;

public interface ReservationService {
    ReservationResponseDTO reserveBook(ReservationRequestDTO requestDTO) throws LibraryException;
    ReservationResponseDTO cancelReservation(Integer reservationId, Integer requesterId) throws LibraryException;
    List<ReservationResponseDTO> getReservationsByUser(Integer userId);
    List<ReservationResponseDTO> getReservationsByBook(Integer bookId);
}