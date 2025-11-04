package com.example.exerciciocrudiii.business.exception;

public class UsuarioNaoEncontradoException extends RuntimeException {
  public UsuarioNaoEncontradoException(String message) {
    super(message);
  }
    public UsuarioNaoEncontradoException() {
        super("Usuario não encontrado!");
    }

}
