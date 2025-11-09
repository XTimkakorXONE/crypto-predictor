package com.backend.util.exception;

public class CryptoCurrencyException extends RuntimeException{
    public CryptoCurrencyException() {
        super();
    }

    public CryptoCurrencyException(String message) {
        super(message);
    }

    public CryptoCurrencyException(String message, Throwable cause) {
        super(message, cause);
    }

    public CryptoCurrencyException(Throwable cause) {
        super(cause);
    }

    protected CryptoCurrencyException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
