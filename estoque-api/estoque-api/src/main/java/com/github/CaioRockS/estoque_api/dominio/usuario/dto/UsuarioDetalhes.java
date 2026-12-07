package com.github.CaioRockS.estoque_api.dominio.usuario.dto;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;
import java.time.LocalDateTime;

// DTO usado para devolver os dados do usuário pela API.
public record UsuarioDetalhes(
        String id,             // Identificador do usuário.
        String nome,            // Nome cadastrado.
        TipoUsuario tipo,       // Perfil ou tipo do usuário.
        LocalDateTime dataCadastro // Data em que foi cadastrado.
) {
}