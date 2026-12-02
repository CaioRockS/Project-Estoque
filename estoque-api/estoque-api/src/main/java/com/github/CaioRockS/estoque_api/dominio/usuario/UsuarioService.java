package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import com.github.CaioRockS.estoque_api.dominio.usuario.mapper.UsuarioMapper;
import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioValidator validator;
    @Autowired
    private UsuarioRepository repository;
    @Autowired
    private UsuarioMapper mapper;

    public UsuarioDetalhes criar(UsuarioForm form){
        validator.validar(form);
        UsuarioEntity entity = mapper.toEntity(form);
        repository.save(entity);
        return mapper.toDetalhes(entity);

    }
}

