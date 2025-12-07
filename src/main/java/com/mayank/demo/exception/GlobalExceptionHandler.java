package com.mayank.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBad(BadRequestException ex) {
        return ResponseEntity.badRequest().body(
                Map.of("error", "BAD_REQUEST", "message", ex.getMessage(), "timestamp", Instant.now())
        );
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFound(NotFoundException ex) {
        return ResponseEntity.status(404).body(
                Map.of("error", "NOT_FOUND", "message", ex.getMessage(), "timestamp", Instant.now())
        );
    }
}
