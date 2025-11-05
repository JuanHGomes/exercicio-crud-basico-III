package com.example.exerciciocrudiii.business.exception;

import com.example.exerciciocrudiii.business.dto.ErrorDto;
import com.example.exerciciocrudiii.business.dto.ValidationErrorDetailsDto;
import com.example.exerciciocrudiii.business.dto.ValidationErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDto> methodArgumentNotValidException(MethodArgumentNotValidException exception){

        List<ValidationErrorDetailsDto> validationErrorDetais = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> new ValidationErrorDetailsDto(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ValidationErrorDto.builder()
                .timestamp(LocalDateTime.now())
                .error("VALIDATION_ERROR")
                .message("Erro na validação dos campos")
                .details(validationErrorDetais)
                .build());

    }

}
