package com.vanni.us.exception;


import com.vanni.us.response.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {

        log.error("Resource not found: {}", ex.getMessage());

        return new ResponseEntity<>(
                ErrorResponse.builder()
                        .success(false)
                        .error("NOT_FOUND")
                        .details(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build(),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {

        log.error("Unexpected error: ", ex);

        return new ResponseEntity<>(
                ErrorResponse.builder()
                        .success(false)
                        .error("INTERNAL_SERVER_ERROR")
                        .details(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
