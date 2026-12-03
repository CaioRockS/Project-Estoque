package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.common.validation.CampoInvalido;
import com.github.CaioRockS.estoque_api.common.validation.ValidationResult;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UsuarioValidator {

    @Autowired
    private UsuarioRepository repository;

    public ValidationResult validar(UsuarioForm form){
        var result = ValidationResult.novo();

        if(repository.findByNome(form.nome()).isPresent()){
            result.add(new CampoInvalido("nome", "Já cadastrado."));
        }

        return result;
    }
}
