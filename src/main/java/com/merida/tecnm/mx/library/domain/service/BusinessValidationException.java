package com.merida.tecnm.mx.library.domain.service;

public class BusinessValidationException extends RuntimeException {
    public BusinessValidationException(String message) {
        super(message);
    }
}
