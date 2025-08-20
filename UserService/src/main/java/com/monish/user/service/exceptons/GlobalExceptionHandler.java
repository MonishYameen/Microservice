/*
package com.monish.user.service.exceptons;

import com.monish.user.service.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.monish.user.service.payload.ApiResponse.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handlerResourceNotFoundException(ResourceNotFoundException ex){
                String message = ex.getMessage();
                ApiResponse response = builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();
                return new ResponseEntity<ApiResponse>(response,HttpStatus.NOT_FOUND);
    }
}
*/
