package com.delivery.customer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MismatchedCustomerException extends RuntimeException {
    public MismatchedCustomerException(String message) {
        super(message);
    }
}