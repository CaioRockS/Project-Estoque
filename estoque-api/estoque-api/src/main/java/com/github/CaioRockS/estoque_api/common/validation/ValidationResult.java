package com.github.CaioRockS.estoque_api.common.validation;

import java.util.ArrayList;
import java.util.List;

// Acumula os erros encontrados ao validar os dados recebidos.
public class ValidationResult {

    // Lista de erros de validação.
    private List<CampoInvalido> campoInvalidos;

    // O construtor é privado para incentivar a criação pelo método novo().
    private ValidationResult(List<CampoInvalido> campoInvalidos) {
        this.campoInvalidos = campoInvalidos;
    }

    // Cria um resultado de validação inicialmente sem erros.
    public static ValidationResult novo() {
        return new ValidationResult(new ArrayList<>());
    }

    // Adiciona um erro à lista.
    public void add(CampoInvalido camposInvalidos) {
        this.campoInvalidos.add(camposInvalidos);
    }

    // Retorna todos os erros acumulados.
    public List<CampoInvalido> getCampoInvalidos() {
        return campoInvalidos;
    }

    // Informa se a lista contém algum erro.
    public boolean isInvalido() {
        return !campoInvalidos.isEmpty();
    }
}