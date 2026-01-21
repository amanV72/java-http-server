package org.example.Http;

public class HttpPArsingException extends Exception{
    private final HttpStatusCode errorCode;

    public HttpPArsingException(HttpStatusCode errorCode) {
        super(errorCode.MESSAGE);
        this.errorCode = errorCode;
    }

    public HttpStatusCode getErrorCode() {
        return errorCode;
    }
}
