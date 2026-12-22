package com.agromarket.exception;

public class StockReservationConflictException extends Exception {

    public StockReservationConflictException(String message) {
        super(message);
    }
}