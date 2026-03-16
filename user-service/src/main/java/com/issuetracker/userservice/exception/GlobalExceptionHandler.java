package com.issuetracker.userservice.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.issuetracker.userservice.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(GlobalException.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(GlobalException ex){

        ErrorResponse error=new ErrorResponse();
        error.setMessage(ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}