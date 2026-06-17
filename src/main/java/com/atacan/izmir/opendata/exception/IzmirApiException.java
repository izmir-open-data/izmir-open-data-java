package com.atacan.izmir.opendata.exception;

/**
 * Exception thrown when the API returns an HTTP error (4xx or 5xx).
 */
public class IzmirApiException extends IzmirDataException {
    
    private final int statusCode;
    private final String responseBody;

    public IzmirApiException(String message, int statusCode, String responseBody) {
        super(message);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
