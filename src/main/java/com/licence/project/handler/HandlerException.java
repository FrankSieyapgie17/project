package com.licence.project.handler;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Collections;

@RestControllerAdvice
public class HandlerException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CodeErrors> handlerException(EntityNotFoundException exception, WebRequest response){
        HttpStatus notFound =  HttpStatus.NOT_FOUND;
        CodeErrors codeErrors = CodeErrors.builder()
                .code(exception.getErrorCodes())
                .message(exception.getMessage())
                .http(notFound.value())
                .build();
        return new  ResponseEntity<>(codeErrors, notFound);

    }
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<CodeErrors> handlerException(InvalidOperationException exception, WebRequest response) {
        HttpStatus badRequest = HttpStatus.BAD_REQUEST;

        CodeErrors codeErrors = CodeErrors.builder()
                .code(exception.getErrorCodes())
                .message(exception.getMessage())
                .http(badRequest.value())
                .build();

        return new ResponseEntity<>(codeErrors, badRequest);
    }

    @ExceptionHandler(InvalidEntity.class)
    public ResponseEntity<CodeErrors> handlerException(InvalidEntity exception, WebRequest response) {
        HttpStatus badRequest = HttpStatus.BAD_REQUEST;

        CodeErrors codeErrors = CodeErrors.builder()
                .code(exception.getErrorCodes())
                .message(exception.getMessage())
                .http(badRequest.value())
                .errors(exception.getErrors())
                .build();

        return new ResponseEntity<>(codeErrors, badRequest);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<CodeErrors> handlerException(BadCredentialsException exception, WebRequest response) {
        HttpStatus badRequest = HttpStatus.BAD_REQUEST;

       final CodeErrors codeErrors = CodeErrors.builder()
            .code(ErrorCodes.BAD_CREDENTIALS)
                .message(exception.getMessage())
                .http(badRequest.value())
                .errors(Collections.singletonList("Login et / ou mot de passe incorrect"))
                .build();

        return new ResponseEntity<>(codeErrors, badRequest);
    }
}
