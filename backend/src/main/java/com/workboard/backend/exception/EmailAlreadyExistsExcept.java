package com.workboard.backend.exception;

public class EmailAlreadyExistsExcept extends RuntimeException{
    public EmailAlreadyExistsExcept(String message){
        super(message);
    }
}
