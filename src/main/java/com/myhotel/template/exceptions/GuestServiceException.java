package com.myhotel.template.exceptions;

public class GuestServiceException extends RuntimeException {
    public GuestServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}

