package com.library.lms.service.Impl;

import com.library.lms.entity.BookEntity;
import com.library.lms.entity.ReservationEntity;
import com.library.lms.entity.UserEntity;
import com.library.lms.enums.RecordStatusEnums;
import com.library.lms.enums.ReservationStatusEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.mapper.ReservationMapper;
import com.library.lms.payload.ReservationRequestDTO;
import com.library.lms.payload.ReservationResponseDTO;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.RecordRepository;
import com.library.lms.repository.ReservationRepository;
import com.library.lms.repository.UserRepository;
import com.library.lms.service.Interface.ReservationService;
import com.library.lms.util.GenericExceptions;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final RecordRepository recordRepository;

    @Override
    @Transactional
    public ReservationResponseDTO reserveBook(ReservationRequestDTO requestDTO) throws LibraryException {
        UserEntity user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> GenericExceptions.userNotFound(requestDTO.getUserId()));

        BookEntity book = bookRepository.findById(requestDTO.getBookId())
                .orElseThrow(() -> GenericExceptions.bookNotFound(requestDTO.getBookId()));

        long borrowedCopies = recordRepository.countByBookBookIdAndStatus(book.getBookId(), RecordStatusEnums.BORROWED);
        long availableCopies = book.getTotalCopies() - borrowedCopies;
        if (availableCopies > 0) {
            throw GenericExceptions.bookAlreadyAvailable(book.getBookId());
        }

        boolean alreadyReserved = reservationRepository.existsByUserUserIdAndBookBookIdAndStatus(
                user.getUserId(), book.getBookId(), ReservationStatusEnums.ACTIVE);
        if (alreadyReserved) {
            throw GenericExceptions.duplicateActiveReservation(user.getUserId(), book.getBookId());
        }

        ReservationEntity reservation = ReservationEntity.builder()
                .user(user)
                .book(book)
                .reservationDate(LocalDate.now())
                .status(ReservationStatusEnums.ACTIVE)
                .build();

        ReservationEntity saved = reservationRepository.save(reservation);
        return ReservationMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ReservationResponseDTO cancelReservation(Integer reservationId, Integer requesterId) throws LibraryException {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> GenericExceptions.reservationNotFound(reservationId));

        if (!reservation.getUser().getUserId().equals(requesterId)) {
            throw GenericExceptions.unauthorizedAccess("You are not allowed to cancel another user's reservation");
        }

        if (reservation.getStatus() != ReservationStatusEnums.ACTIVE) {
            throw GenericExceptions.reservationNotActive(reservationId);
        }

        reservation.setStatus(ReservationStatusEnums.CANCELLED);
        ReservationEntity updated = reservationRepository.save(reservation);
        return ReservationMapper.toResponse(updated);
    }

    @Override
    public List<ReservationResponseDTO> getReservationsByUser(Integer userId) {
        return reservationRepository.findByUserUserId(userId).stream()
                .map(ReservationMapper::toResponse)
                .toList();
    }

    @Override
    public List<ReservationResponseDTO> getReservationsByBook(Integer bookId) {
        return reservationRepository.findByBookBookId(bookId).stream()
                .map(ReservationMapper::toResponse)
                .toList();
    }
}