package com.atacan.izmir.opendata.exception;

/**
 * Base unchecked exception for all Izmir Open Data SDK errors.
 */
public class IzmirDataException extends RuntimeException {
    
    public IzmirDataException(String message) {
        super(message);
    }
    
    public IzmirDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
