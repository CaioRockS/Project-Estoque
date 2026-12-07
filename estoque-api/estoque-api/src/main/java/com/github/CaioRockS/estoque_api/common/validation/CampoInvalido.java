package com.github.CaioRockS.estoque_api.common.validation;

// Record que representa um erro: identifica o campo e explica o problema.
public record CampoInvalido(String campo, String erro) {
}