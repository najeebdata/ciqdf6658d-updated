package com.najeeb.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<String> handleThrowable(HttpServletRequest request, Throwable exception) {
        return new ResponseEntity<String>("Unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
