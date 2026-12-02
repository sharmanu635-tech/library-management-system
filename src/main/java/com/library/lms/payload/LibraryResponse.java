package com.library.lms.payload;

import com.library.lms.util.MessageUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibraryResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public static <T> LibraryResponse<T> successResponse(String code, T data) {
        return LibraryResponse.<T>builder()
                .success(true)
                .message(MessageUtil.getSuccessMessage(code))
                .data(data)
                .build();
    }

    public static <T> LibraryResponse<T> errorResponse(String code, Object... args) {
        return LibraryResponse.<T>builder()
                .success(false)
                .message(MessageUtil.getErrorMessage(code, args))
                .data(null)
                .build();
    }
}