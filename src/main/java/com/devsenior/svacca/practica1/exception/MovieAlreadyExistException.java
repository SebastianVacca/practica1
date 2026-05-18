package com.devsenior.svacca.practica1.exception;

public class MovieAlreadyExistException extends RuntimeException {
    
    public MovieAlreadyExistException(String message) {
        super(message);
    }
}
