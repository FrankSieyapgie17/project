package com.licence.project.Exception;

import lombok.Getter;

import java.util.List;

@Getter
public class InvalidEntity extends RuntimeException {

    private ErrorCodes  errorCodes;
    private List<String> errors;

    public InvalidEntity(String message){
        super(message);
    }
    public InvalidEntity(String message, Throwable cause){
        super(message,cause);
    }
    public InvalidEntity(String message, Throwable cause, ErrorCodes errorCodes){
        super(message, cause);
        this.errorCodes = errorCodes;
    }
    public InvalidEntity(String message, ErrorCodes errorCodes, List<String> errors){
        super(message);
        this.errorCodes = errorCodes;
        this.errors = errors;
    }

}
