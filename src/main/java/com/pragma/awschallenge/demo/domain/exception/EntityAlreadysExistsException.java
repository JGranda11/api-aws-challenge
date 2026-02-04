package com.pragma.awschallenge.demo.domain.exception;

public class EntityAlreadysExistsException extends RuntimeException {
    public EntityAlreadysExistsException(String message) {
        super(message);
    }
    public EntityAlreadysExistsException(String className, String id){
        super(String.format(
               "An entity of type '%s' with id '%s' already exists",
                className,
                id
        ));
    }
}
