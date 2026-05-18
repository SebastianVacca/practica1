package com.devsenior.svacca.practica1.config;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.devsenior.svacca.practica1.exception.MovieAlreadyExistException;
import com.devsenior.svacca.practica1.exception.ResourceNotFoundException;
import com.devsenior.svacca.practica1.model.dto.ApiErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse<List<String>>> handleValidationsErrors(MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        var messages = ex.getAllErrors().stream()
                .map(e -> e.getDefaultMessage())
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse<List<String>>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST,
                        messages, request.getRequestURI()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request.getRequestURI()));
    }

    @ExceptionHandler(MovieAlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleMovieAlreadyExistsException(MovieAlreadyExistException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(),
            HttpStatus.CONFLICT,
            ex.getMessage(),
            request.getRequestURI()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse<String>> handleGenericException(Exception ex, HttpServletRequest request) {
        log.error("Excepción general no manejada en {}: {}",
                request.getRequestURI(), ex.getMessage());
        ex.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR,
            ex.getMessage(),
            request.getRequestURI()));
    }
}
