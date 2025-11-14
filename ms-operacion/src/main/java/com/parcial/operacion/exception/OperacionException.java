package com.parcial.operacion.exception;

public class OperacionException extends RuntimeException {
    
    public OperacionException(String message) {
        super(message);
    }
    
    public OperacionException(String message, Throwable cause) {
        super(message, cause);
    }
}
