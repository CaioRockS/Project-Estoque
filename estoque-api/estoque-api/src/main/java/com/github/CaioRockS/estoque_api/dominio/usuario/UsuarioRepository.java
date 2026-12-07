package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

// Interface de acesso ao banco de dados para a entidade UsuarioEntity.
// JpaRepository fornece operações como save(), findById() e delete().
public interface UsuarioRepository
        extends JpaRepository<UsuarioEntity, UUID> {

    // O Spring Data cria a consulta pelo nome do método.
    // Optional indica que pode haver ou não um usuário com esse nome.
    Optional<UsuarioEntity> findByNome(String nome);
}