package com.example.event_ledger_api.exception;



public class BadRequestException extends RuntimeException {
    public BadRequestException(String msg) {
        super(msg);
    }
}