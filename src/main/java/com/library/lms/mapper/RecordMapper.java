package com.library.lms.mapper;

import com.library.lms.entity.RecordEntity;
import com.library.lms.payload.RecordResponseDTO;
import com.library.lms.util.DateUtil;

public class RecordMapper {

    private RecordMapper() {
    }

    public static RecordResponseDTO toResponse(RecordEntity record) {
        return RecordResponseDTO.builder()
                .id(record.getId())
                .userId(record.getUser().getUserId())
                .userName(record.getUser().getName())
                .bookId(record.getBook().getBookId())
                .bookTitle(record.getBook().getTitle())
                .borrowDate(record.getBorrowDate())
                .dueDate(DateUtil.calculateDueDate(record.getBorrowDate()))
                .returnDate(record.getReturnDate())
                .status(record.getStatus().name())
                .fineAmount(record.getFineAmount())
                .build();
    }
}