package com.example.practice.exception;

public class GlobalExceptionHandler {

    public ResponseEntity<Map<String, Object>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return null;
    }

    public ResponseEntity<Map<String, Object>> handleDuplicateResourceException(DuplicateResourceException ex) {
        return null;
    }

    public ResponseEntity<Map<String, Object>> handleBadRequestException(BadRequestException ex) {
        return null;
    }

    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {
        return null;
    }

    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        return null;
    }
}
