package com.backend.util.exception;

public class AuthExceptionCustom extends RuntimeException{
    public AuthExceptionCustom() {
        super();
    }

    public AuthExceptionCustom(String message) {
        super(message);
    }

    public AuthExceptionCustom(String message, Throwable cause) {
        super(message, cause);
    }

    public AuthExceptionCustom(Throwable cause) {
        super(cause);
    }

    protected AuthExceptionCustom(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
