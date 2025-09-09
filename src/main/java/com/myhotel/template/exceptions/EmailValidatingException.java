package com.myhotel.template.exceptions;

public class EmailValidatingException extends RuntimeException {
    public EmailValidatingException(String message) {
        super(message);
    }
}
