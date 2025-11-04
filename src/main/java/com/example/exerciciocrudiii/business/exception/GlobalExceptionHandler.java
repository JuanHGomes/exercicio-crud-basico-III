package com.example.exerciciocrudiii.business.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<Object> usuarioNaoEncontradoExceptioHandle(UsuarioNaoEncontradoException exception){
        Map<String, Object> body = new HashMap<>();

        body.put("Timestamp", LocalDateTime.now());
        body.put("error", HttpStatus.NOT_FOUND);
        body.put("message", exception.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

}
