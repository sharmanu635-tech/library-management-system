package com.library.lms.service.Interface;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.RecordRequestDTO;
import com.library.lms.payload.RecordResponseDTO;

import java.util.List;

public interface RecordService {
    RecordResponseDTO borrowBook(RecordRequestDTO requestDTO) throws LibraryException;
    RecordResponseDTO returnBook(Integer recordId, Integer requesterId) throws LibraryException;
    List<RecordResponseDTO> getRecordsByUser(Integer userId);
    List<RecordResponseDTO> getRecordsByBook(Integer bookId);
}