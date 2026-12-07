package com.github.CaioRockS.estoque_api.common.exceptions;

// Exceção usada quando a aplicação procura um registro que não existe.
public class RegistroNaoEncontradoException extends RuntimeException {

    // Cria a exceção com uma mensagem padrão.
    public RegistroNaoEncontradoException() {
        super("Registro não encontrado.");
    }
}