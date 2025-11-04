package com.example.exerciciocrudiii.business.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record SalvarUsuarioRequest (
        @NotEmpty(message = "O nome é obrigatório") String nome,
        @Email @NotEmpty(message = "O email é obrigatório") String email
        ){
}
