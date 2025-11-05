package com.example.exerciciocrudiii.business.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record ValidationErrorDto (
        LocalDateTime timestamp,
        String error,
        String message,
        List<ValidationErrorDetailsDto> details
){
}
