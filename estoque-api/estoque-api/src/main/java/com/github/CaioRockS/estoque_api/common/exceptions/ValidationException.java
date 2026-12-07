package com.github.CaioRockS.estoque_api.common.exceptions;

import com.github.CaioRockS.estoque_api.common.validation.CampoInvalido;
import java.util.List;

// Exceção que carrega a lista de erros encontrados durante uma validação.
public class ValidationException extends RuntimeException {

    // Guarda os campos inválidos e suas respectivas mensagens.
    private final List<CampoInvalido> camposInvalidos;

    public ValidationException(List<CampoInvalido> camposInvalidos) {
        super("Erro de validação.");
        this.camposInvalidos = camposInvalidos;
    }

    // Permite que o handler consulte os erros e os inclua na resposta HTTP.
    public List<CampoInvalido> getCamposInvalidos() {
        return camposInvalidos;
    }
}