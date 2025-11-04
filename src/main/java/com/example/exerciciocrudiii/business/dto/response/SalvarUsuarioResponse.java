package com.example.exerciciocrudiii.business.dto.response;

import lombok.Builder;

import java.util.UUID;

@Builder
public record SalvarUsuarioResponse(
        String id,
        String email,
        String nome
) {
}
