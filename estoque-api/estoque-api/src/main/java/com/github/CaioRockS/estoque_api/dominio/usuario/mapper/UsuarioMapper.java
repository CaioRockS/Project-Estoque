package com.github.CaioRockS.estoque_api.dominio.usuario.mapper;

import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

// O MapStruct gera a implementação deste mapper.
// componentModel = "spring" permite que o Spring injete essa implementação.
@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    // Converte os dados recebidos da API em uma entidade para persistência.
    UsuarioEntity toEntity(UsuarioForm form);

    // Converte uma entidade em dados de resposta para a API.
    UsuarioDetalhes toDetalhes(UsuarioEntity entity);

    // Atualiza a entidade existente usando os dados do formulário.
    // MappingTarget indica que o objeto recebido deve ser alterado.
    void update(
            @MappingTarget UsuarioEntity entity,
            UsuarioForm dadosAtualizado
    );
}