package com.atacan.izmir.opendata.exception;

/**
 * Exception thrown when there is a network issue, such as timeout or connection failure.
 */
public class IzmirNetworkException extends IzmirDataException {
    
    public IzmirNetworkException(String message, Throwable cause) {
        super(message, cause);
    }
}
