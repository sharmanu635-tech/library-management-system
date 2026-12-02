package com.library.lms.controller;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.LibraryResponse;
import com.library.lms.payload.ReservationRequestDTO;
import com.library.lms.payload.ReservationResponseDTO;
import com.library.lms.service.Interface.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<LibraryResponse<ReservationResponseDTO>> reserveBook(@Valid @RequestBody ReservationRequestDTO requestDTO) throws LibraryException {
        ReservationResponseDTO reservation = reservationService.reserveBook(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(LibraryResponse.successResponse("BOOK_RESERVED", reservation));
    }

    @PutMapping("/{reservationId}/cancel")
    public ResponseEntity<LibraryResponse<ReservationResponseDTO>> cancelReservation(@PathVariable Integer reservationId,
                                                                                     @RequestHeader("X-User-Id") Integer requesterId) throws LibraryException {
        ReservationResponseDTO reservation = reservationService.cancelReservation(reservationId, requesterId);
        return ResponseEntity.ok(LibraryResponse.successResponse("RESERVATION_CANCELLED", reservation));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<LibraryResponse<List<ReservationResponseDTO>>> getReservationsByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(LibraryResponse.successResponse("RESERVATIONS_BY_USER_FETCHED", reservationService.getReservationsByUser(userId)));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<LibraryResponse<List<ReservationResponseDTO>>> getReservationsByBook(@PathVariable Integer bookId) {
        return ResponseEntity.ok(LibraryResponse.successResponse("RESERVATIONS_BY_BOOK_FETCHED", reservationService.getReservationsByBook(bookId)));
    }
}