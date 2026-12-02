package com.github.CaioRockS.estoque_api.dominio.usuario.dto;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;

// Data Access Object
public record UsuarioForm(String nome, TipoUsuario tipo) {

}
