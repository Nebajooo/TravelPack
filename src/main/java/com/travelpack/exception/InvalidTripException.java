package com.travelpack.exception;

public class InvalidTripException extends RuntimeException {

    public InvalidTripException(String message) {
        super(message);
    }

    public InvalidTripException(String message, Throwable cause) {
        super(message, cause);
    }
}