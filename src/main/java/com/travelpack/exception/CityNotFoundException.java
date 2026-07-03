package com.travelpack.exception;

public class CityNotFoundException extends RuntimeException {

    public CityNotFoundException(String city) {
        super("City not found: " + city);
    }

    public CityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}