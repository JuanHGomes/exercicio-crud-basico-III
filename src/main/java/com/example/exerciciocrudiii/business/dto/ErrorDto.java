package com.example.exerciciocrudiii.business.dto;

import lombok.Builder;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
public record ErrorDto(
        LocalDateTime timestamp,
        String error,
        String  mensagem
) {
}
