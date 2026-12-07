package com.github.CaioRockS.estoque_api.dominio.usuario.dto;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// DTO que representa os dados recebidos para criar ou atualizar um usuário.
public record UsuarioForm(
        // Exige que o nome não seja nulo, vazio ou composto só por espaços.
        @NotBlank(message = "Campo obrigatorio!")
        String nome,

        // Exige que o tipo do usuário seja informado.
        @NotNull(message = "Campo obrigatorio!")
        TipoUsuario tipo
) {
}