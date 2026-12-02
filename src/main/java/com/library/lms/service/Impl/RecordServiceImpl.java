package com.library.lms.service.Impl;

import com.library.lms.entity.BookEntity;
import com.library.lms.entity.RecordEntity;
import com.library.lms.entity.ReservationEntity;
import com.library.lms.entity.UserEntity;
import com.library.lms.enums.MembershipStatusEnums;
import com.library.lms.enums.RecordStatusEnums;
import com.library.lms.enums.ReservationStatusEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.mapper.RecordMapper;
import com.library.lms.payload.RecordRequestDTO;
import com.library.lms.payload.RecordResponseDTO;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.RecordRepository;
import com.library.lms.repository.ReservationRepository;
import com.library.lms.repository.UserRepository;
import com.library.lms.service.Interface.RecordService;
import com.library.lms.util.Constants;
import com.library.lms.util.DateUtil;
import com.library.lms.util.GenericExceptions;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordServiceImpl implements RecordService {

    private final RecordRepository recordRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    @Override
    @Transactional
    public RecordResponseDTO borrowBook(RecordRequestDTO requestDTO) throws LibraryException {
        UserEntity user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> GenericExceptions.userNotFound(requestDTO.getUserId()));

        if (user.getMembershipStatus() != MembershipStatusEnums.ACTIVE) {
            throw GenericExceptions.userNotActive(user.getUserId());
        }

        long activeBorrowCount = recordRepository.countByUserUserIdAndStatus(
                user.getUserId(), RecordStatusEnums.BORROWED);
        if (activeBorrowCount >= Constants.MAX_BOOKS_PER_USER) {
            throw GenericExceptions.borrowLimitExceeded(user.getUserId());
        }

        BookEntity book = bookRepository.findById(requestDTO.getBookId())
                .orElseThrow(() -> GenericExceptions.bookNotFound(requestDTO.getBookId()));

        long borrowedCopies = recordRepository.countByBookBookIdAndStatus(book.getBookId(), RecordStatusEnums.BORROWED);
        long availableCopies = book.getTotalCopies() - borrowedCopies;
        if (availableCopies <= 0) {
            throw GenericExceptions.bookNotAvailable(book.getBookId());
        }

        RecordEntity record = RecordEntity.builder()
                .user(user)
                .book(book)
                .borrowDate(LocalDate.now())
                .status(RecordStatusEnums.BORROWED)
                .fineAmount(0.0)
                .build();

        RecordEntity saved = recordRepository.save(record);
        return RecordMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public RecordResponseDTO returnBook(Integer recordId, Integer requesterId) throws LibraryException {
        RecordEntity record = recordRepository.findById(recordId)
                .orElseThrow(() -> GenericExceptions.recordNotFound(recordId));

        if (!record.getUser().getUserId().equals(requesterId)) {
            throw GenericExceptions.unauthorizedAccess("You are not allowed to modify another user's record");
        }

        if (record.getStatus() == RecordStatusEnums.RETURNED) {
            throw GenericExceptions.bookAlreadyReturned(recordId);
        }

        LocalDate today = LocalDate.now();
        LocalDate dueDate = DateUtil.calculateDueDate(record.getBorrowDate());
        double fine = DateUtil.calculateFine(dueDate, today);

        record.setReturnDate(today);
        record.setStatus(RecordStatusEnums.RETURNED);
        record.setFineAmount(fine);
        RecordEntity updated = recordRepository.save(record);

        fulfillOldestReservationIfAny(record.getBook().getBookId());

        return RecordMapper.toResponse(updated);
    }

    @Override
    public List<RecordResponseDTO> getRecordsByUser(Integer userId) {
        return recordRepository.findByUserUserId(userId).stream()
                .map(RecordMapper::toResponse)
                .toList();
    }

    @Override
    public List<RecordResponseDTO> getRecordsByBook(Integer bookId) {
        return recordRepository.findByBookBookId(bookId).stream()
                .map(RecordMapper::toResponse)
                .toList();
    }

    private void fulfillOldestReservationIfAny(Integer bookId) {
        reservationRepository.findFirstByBookBookIdAndStatusOrderByReservationDateAsc(
                bookId, ReservationStatusEnums.ACTIVE
        ).ifPresent(reservation -> {
            reservation.setStatus(ReservationStatusEnums.FULFILLED);
            reservationRepository.save(reservation);
        });
    }
}