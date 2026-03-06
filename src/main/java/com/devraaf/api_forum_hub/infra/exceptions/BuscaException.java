package com.devraaf.api_forum_hub.infra.exceptions;

import org.springframework.http.HttpStatus;

public class BuscaException extends RuntimeException {
    private HttpStatus status;
    public BuscaException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
