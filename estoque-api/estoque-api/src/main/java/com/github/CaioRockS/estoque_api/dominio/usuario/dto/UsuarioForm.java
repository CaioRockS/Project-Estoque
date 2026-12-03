package com.github.CaioRockS.estoque_api.dominio.usuario.dto;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Data Access Object
public record UsuarioForm(
        @NotBlank(message = "Campo obrigatorio!")
        String nome,
        @NotNull(message = "Campo obrigatorio!")
        TipoUsuario tipo) {

}
