package com.backend.util.exception;

public class PricePointException extends RuntimeException{
    public PricePointException() {
        super();
    }

    public PricePointException(String message) {
        super(message);
    }

    public PricePointException(String message, Throwable cause) {
        super(message, cause);
    }

    public PricePointException(Throwable cause) {
        super(cause);
    }

    protected PricePointException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
