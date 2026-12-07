package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.common.validation.CampoInvalido;
import com.github.CaioRockS.estoque_api.common.validation.ValidationResult;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// Registra o validador como componente que pode ser injetado pelo Spring.
@Component
public class UsuarioValidator {

    // Usado para consultar se o nome já está cadastrado.
    @Autowired
    private UsuarioRepository repository;

    // Verifica as regras de negócio para os dados do formulário.
    public ValidationResult validar(UsuarioForm form) {
        var result = ValidationResult.novo();

        // Adiciona um erro se já existir um usuário com o mesmo nome.
        if (repository.findByNome(form.nome()).isPresent()) {
            result.add(new CampoInvalido("nome", "Já cadastrado."));
        }

        // Devolve a lista de problemas encontrados.
        return result;
    }
}