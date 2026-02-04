package com.pragma.awschallenge.demo.infrastructure.configuration.advisor;

import com.pragma.awschallenge.demo.domain.exception.EntityAlreadysExistsException;
import com.pragma.awschallenge.demo.domain.exception.EntityNotFoundException;
import com.pragma.awschallenge.demo.infrastructure.configuration.advisor.response.ExceptionResponse;
import com.pragma.awschallenge.demo.infrastructure.util.ExceptionResponseBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionAdvisor {

    @ExceptionHandler
    public ResponseEntity<ExceptionResponse> handleEntityNotFound(EntityNotFoundException e){
        return ExceptionResponseBuilder.buildResponse(e, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(EntityAlreadysExistsException.class)
    public ResponseEntity<ExceptionResponse> handleEntityAlreadyExists(EntityAlreadysExistsException e){
        return ExceptionResponseBuilder.buildResponse(e, HttpStatus.CONFLICT);
    }
}
