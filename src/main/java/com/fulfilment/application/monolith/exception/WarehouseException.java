package com.fulfilment.application.monolith.exception;

import jakarta.ws.rs.core.Response.Status;


public class WarehouseException extends RuntimeException {
    public String message;
    public Status statusCode;

    public WarehouseException(String message, Status statusCode) {
        super();
        this.message = message;
        this.statusCode = statusCode;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Status getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Status statusCode) {
        this.statusCode = statusCode;
    }
}
