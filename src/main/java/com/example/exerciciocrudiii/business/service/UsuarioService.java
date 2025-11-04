package com.example.exerciciocrudiii.business.service;

import com.example.exerciciocrudiii.business.dto.request.SalvarUsuarioRequest;
import com.example.exerciciocrudiii.business.exception.UsuarioNaoEncontradoException;
import com.example.exerciciocrudiii.infrastructure.entity.Usuario;
import com.example.exerciciocrudiii.infrastructure.mapper.UsuarioMapper;
import com.example.exerciciocrudiii.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepositoryory;


    public Usuario salvarNovoUsuario(SalvarUsuarioRequest request){
        return usuarioRepositoryory.save(UsuarioMapper.map(request));
    }

    public Usuario getUsuarioByEmail(String email){
       return usuarioRepositoryory.findUsuarioByEmail(email).orElseThrow(UsuarioNaoEncontradoException::new);
    }

    public void deletarUaurioByEmail(String email){
        usuarioRepositoryory.delete(getUsuarioByEmail(email));
    }

    public Usuario atualizarUsuarioPorEmail(String email, SalvarUsuarioRequest request){
        Usuario usuario = getUsuarioByEmail(email);

        return  usuarioRepositoryory.save(
                Usuario.builder()
                        .email(request.email() != null ? request.email() : usuario.getEmail())
                        .nome(request.nome() != null ? request.nome() : usuario.getNome())
                        .build()
        );

    }
}
