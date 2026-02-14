package com.automotriz.inventario_autos.exception;

import java.util.Date;

public class ErrorResponse {
    private int status;
    private String message;
    private Date timestamp;
    private String details;

    public ErrorResponse(int status, String message, Date timestamp, String details) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
        this.details = details;
    }

    // Getters
    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public Date getTimestamp() { return timestamp; }
    public String getDetails() { return details; }
}