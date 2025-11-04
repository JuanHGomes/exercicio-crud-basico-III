package com.example.exerciciocrudiii.controller;

import com.example.exerciciocrudiii.business.dto.request.SalvarUsuarioRequest;
import com.example.exerciciocrudiii.business.dto.response.SalvarUsuarioResponse;
import com.example.exerciciocrudiii.business.service.UsuarioService;
import com.example.exerciciocrudiii.infrastructure.mapper.UsuarioMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @Tag(name = "Criar usuarios")
    @Operation(summary = "Salva um novo usuário",
    description = "Cria e salva um novo usuário utilizando um email e uma senha")
    @ApiResponse(responseCode = "201", description = "Usuario criado e salvo com sucesso!")
    @PostMapping()
    public ResponseEntity<SalvarUsuarioResponse> salvarUsuario(@Valid @RequestBody SalvarUsuarioRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(UsuarioMapper
                        .toResponse(usuarioService
                                .salvarNovoUsuario(request)));


    }

    @Tag(name = "Buscar usuarios")
    @Operation(summary = "Busca um usuário pelo email")
    @GetMapping()
    public ResponseEntity<SalvarUsuarioResponse> buscarUsuarioPorEmail(@RequestParam String email){
       return ResponseEntity.status(HttpStatus.FOUND)
               .body(UsuarioMapper
                       .toResponse(usuarioService
                               .getUsuarioByEmail(email)));
    }

    @Tag(name = "Deletar usuarios ")
    @Operation(summary = "Deleta um usuário pelo email")
    @DeleteMapping()
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUaurioByEmail(email);

        return ResponseEntity.noContent().build();
    }

    @Tag(name = "Alterar usuarios ")
    @Operation(summary = "Altera as informações de um usuario")
    @PatchMapping()
    public ResponseEntity<SalvarUsuarioResponse> atualizarInfoUsuario(@RequestParam String email, @RequestBody SalvarUsuarioRequest request){
        return ResponseEntity.ok(UsuarioMapper
                .toResponse(usuarioService
                        .atualizarUsuarioPorEmail(email, request)));

    }

}
