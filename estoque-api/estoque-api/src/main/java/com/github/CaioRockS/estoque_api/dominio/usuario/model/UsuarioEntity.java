package com.github.CaioRockS.estoque_api.dominio.usuario.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

// Indica que esta classe é salva no banco como uma entidade JPA.
@Entity
// Define o nome da tabela no banco de dados.
@Table(name = "usuario")
// Lombok gera automaticamente getters e setters.
@Getter
@Setter
public class UsuarioEntity {

    // Define o ID como chave primária, gerada pelo banco/JPA.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column
    private UUID id;

    // Coluna obrigatória com limite de 30 caracteres.
    @Column(name = "nome", nullable = false, length = 30)
    private String nome;

    // Armazena o nome do valor do enum como texto no banco.
    @Column(name = "tipo")
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipo;

    // Coluna que guarda a data de cadastro.
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;

    // Executado automaticamente antes de inserir uma nova entidade.
    @PrePersist
    public void prePersist() {
        // Preenche a data de cadastro com o horário atual.
        setDataCadastro(LocalDateTime.now());
    }
}