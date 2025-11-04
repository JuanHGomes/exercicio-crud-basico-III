package com.example.exerciciocrudiii.infrastructure.mapper;

import com.example.exerciciocrudiii.business.dto.request.SalvarUsuarioRequest;
import com.example.exerciciocrudiii.business.dto.response.SalvarUsuarioResponse;
import com.example.exerciciocrudiii.infrastructure.entity.Usuario;

public class UsuarioMapper {

    public static Usuario map(SalvarUsuarioRequest request){
        return  Usuario.builder()
                .nome(request.nome())
                .email(request.email())
                .build();
    }

    public static SalvarUsuarioResponse toResponse(Usuario usuario){
        return  SalvarUsuarioResponse.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .build();
    }
}
