package org.example.demoairbnb2.config;

import org.example.demoairbnb2.util.exeption.RestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AirbnbExceptionHandler {

    @ExceptionHandler(RestException.class)
    public ResponseEntity<String> handleRestException(RestException ex) {
        return ResponseEntity.status(ex.getStatus()).body(ex.getMessage());
    }

}
