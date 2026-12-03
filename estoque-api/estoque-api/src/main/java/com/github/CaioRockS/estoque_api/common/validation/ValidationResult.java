package com.github.CaioRockS.estoque_api.common.validation;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private List<CampoInvalido> campoInvalidos;

    private ValidationResult(List<CampoInvalido> campoInvalidos) {
        this.campoInvalidos = campoInvalidos;
    }

    public static ValidationResult novo(){
        return new ValidationResult(new ArrayList<>());
    }

    public void add(CampoInvalido camposInvalidos){
        this.campoInvalidos.add(camposInvalidos);
    }

    public List<CampoInvalido> getCampoInvalidos(){
        return campoInvalidos;
    }

    public boolean isInvalido(){
        return !campoInvalidos.isEmpty();
    }
}
