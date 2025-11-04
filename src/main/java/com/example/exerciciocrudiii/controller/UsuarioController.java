package com.example.exerciciocrudiii.controller;

import com.example.exerciciocrudiii.business.dto.request.SalvarUsuarioRequest;
import com.example.exerciciocrudiii.business.dto.response.SalvarUsuarioResponse;
import com.example.exerciciocrudiii.business.service.UsuarioService;
import com.example.exerciciocrudiii.infrastructure.mapper.UsuarioMapper;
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

    @PostMapping()
    public ResponseEntity<SalvarUsuarioResponse> salvarUsuario(@Valid @RequestBody SalvarUsuarioRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(UsuarioMapper
                        .toResponse(usuarioService
                                .salvarNovoUsuario(request)));


    }

    @GetMapping()
    public ResponseEntity<SalvarUsuarioResponse> buscarUsuarioPorEmail(@RequestParam String email){
       return ResponseEntity.status(HttpStatus.FOUND)
               .body(UsuarioMapper
                       .toResponse(usuarioService
                               .getUsuarioByEmail(email)));
    }

    @DeleteMapping()
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUaurioByEmail(email);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping()
    public ResponseEntity<SalvarUsuarioResponse> atualizarInfoUsuario(@RequestParam String email, @RequestBody SalvarUsuarioRequest request){
        return ResponseEntity.ok(UsuarioMapper
                .toResponse(usuarioService
                        .atualizarUsuarioPorEmail(email, request)));

    }

}
