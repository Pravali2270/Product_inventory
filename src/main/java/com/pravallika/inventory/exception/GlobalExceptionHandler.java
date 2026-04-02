package com.pravallika.inventory.exception;

import com.pravallika.inventory.dto.ApiError;
import jakarta.persistence.OptimisticLockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


//404 - Resource Not Found
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(
            ProductNotFoundException ex, WebRequest request) {

        log.error("404 Error: {}", ex.getMessage());

        ApiError error = ApiError.builder()
                .status("NOT_FOUND")
                .message(ex.getMessage())
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(
            CategoryNotFoundException ex, WebRequest request) {

        log.error("404 Error: {}", ex.getMessage());

        ApiError error = ApiError.builder()
                .status("NOT_FOUND")
                .message(ex.getMessage())
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InventoryNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(
            InventoryNotFoundException ex, WebRequest request) {

        log.error("404 Error: {}", ex.getMessage());

        ApiError error = ApiError.builder()
                .status("NOT_FOUND")
                .message(ex.getMessage())
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    //400 - Validation failures (DTO validation)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationErrors(
            MethodArgumentNotValidException ex, WebRequest request) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + " : " + err.getDefaultMessage())
                .findFirst()
                .orElse("Validation error");

        log.error("400 Validation Error: {}", message);

        ApiError error = ApiError.builder()
                .status("BAD_REQUEST")
                .message(message)
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // 409 - Optimistic Locking Failure
    @ExceptionHandler(OptimisticLockException.class)
    public ResponseEntity<ApiError> handleOptimisticLock(OptimisticLockException ex, WebRequest request) {

        log.error("409 Conflict (Optimistic Lock): {}", ex.getMessage());

        ApiError error = ApiError.builder()

                .status("CONFLICT")
                .message("The resource was modified by another user. Please try again.")
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    //  400 - Illegal arguments
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex, WebRequest request) {

        log.error("400 Bad Request: {}", ex.getMessage());

        ApiError error = ApiError.builder()
                .status("BAD_REQUEST")
                .message(ex.getMessage())
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // 500 - Catch-all for unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneralException(Exception ex, WebRequest request) {

        log.error("500 Internal Server Error", ex);

        ApiError error = ApiError.builder()
                .status("INTERNAL_SERVER_ERROR")
                .message("Something went wrong on the server.")
                .timestamp(java.time.LocalDateTime.now())
                .path(request.getDescription(false))
                .build();

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
