package com.fulfilment.application.monolith.exception;

import io.quarkus.logging.Log;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.Provider;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

@Provider
public class GlobalExceptionHandler {

    @ServerExceptionMapper
    public Response handleLocationException(LocationException exception) {
        Log.error(exception.getMessage());
        return Response.status(exception.getStatusCode())
                .entity(exception.getMessage())
                .build();
    }

    @ServerExceptionMapper
    public Response handleWebAppFoundException(WebApplicationException exception) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity(exception.getMessage())
                .build();
    }

    @ServerExceptionMapper
    public Response handleWarehouseException(WarehouseException exception) {
        Log.error(exception.getMessage());
        return Response.status(exception.getStatusCode())
                .entity(exception.getMessage())
                .build();
    }

    @ServerExceptionMapper
    public Response handleGenericException(Exception exception) {
        return Response.status(Status.INTERNAL_SERVER_ERROR)
                .entity(exception.getMessage())
                .build();
    }
}
