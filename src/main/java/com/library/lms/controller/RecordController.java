package com.library.lms.controller;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.LibraryResponse;
import com.library.lms.payload.RecordRequestDTO;
import com.library.lms.payload.RecordResponseDTO;
import com.library.lms.service.Interface.RecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService recordService;

    @PostMapping("/borrow")
    public ResponseEntity<LibraryResponse<RecordResponseDTO>> borrowBook(@Valid @RequestBody RecordRequestDTO requestDTO) throws LibraryException {
        RecordResponseDTO record = recordService.borrowBook(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(LibraryResponse.successResponse("BOOK_BORROWED", record));
    }

    @PutMapping("/{recordId}/return")
    public ResponseEntity<LibraryResponse<RecordResponseDTO>> returnBook(@PathVariable Integer recordId,
                                                                         @RequestHeader("X-User-Id") Integer requesterId) throws LibraryException {
        RecordResponseDTO record = recordService.returnBook(recordId, requesterId);
        return ResponseEntity.ok(LibraryResponse.successResponse("BOOK_RETURNED", record));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<LibraryResponse<List<RecordResponseDTO>>> getRecordsByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(LibraryResponse.successResponse("RECORDS_BY_USER_FETCHED", recordService.getRecordsByUser(userId)));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<LibraryResponse<List<RecordResponseDTO>>> getRecordsByBook(@PathVariable Integer bookId) {
        return ResponseEntity.ok(LibraryResponse.successResponse("RECORDS_BY_BOOK_FETCHED", recordService.getRecordsByBook(bookId)));
    }
}