package com.github.CaioRockS.estoque_api.dominio.usuario.dto;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;

import java.time.LocalDateTime;

public record UsuarioDetalhes(
        String id, String nome, TipoUsuario tipo, LocalDateTime dataCadastro) {
}
