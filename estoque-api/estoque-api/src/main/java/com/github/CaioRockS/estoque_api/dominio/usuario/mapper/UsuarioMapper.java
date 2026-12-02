package com.github.CaioRockS.estoque_api.dominio.usuario.mapper;

import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioEntity toEntity(UsuarioForm form);

    UsuarioDetalhes toDetalhes(UsuarioEntity entity);
}
