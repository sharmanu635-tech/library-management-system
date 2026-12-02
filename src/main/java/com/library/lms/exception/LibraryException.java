package com.library.lms.exception;

import com.library.lms.util.MessageUtil;
import org.springframework.http.HttpStatus;

public class LibraryException extends Exception {

    private final String code;
    private final HttpStatus status;
    private final Object[] args;

    public LibraryException(String code, Object... args) {
        super(MessageUtil.getErrorMessage(code, args));
        this.code = code;
        this.status = MessageUtil.getErrorStatus(code);
        this.args = args;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public Object[] getArgs() {
        return args;
    }
}