package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, UUID> {

}
