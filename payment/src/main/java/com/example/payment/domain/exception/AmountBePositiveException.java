package com.example.payment.domain.exception;

public class AmountBePositiveException extends RuntimeException {
    public AmountBePositiveException(String message) {
        super(message);
    }
    
}
