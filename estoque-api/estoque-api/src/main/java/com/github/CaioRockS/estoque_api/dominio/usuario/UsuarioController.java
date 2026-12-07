package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

// Indica que esta classe recebe requisições REST e devolve respostas HTTP.
@RestController
// Define o início do endereço dos endpoints: /usuarios.
@RequestMapping("usuarios")
public class UsuarioController {

    // O Spring injeta o serviço que executa as operações de usuário.
    @Autowired
    private UsuarioService service;

    // Recebe POST /usuarios para criar um usuário.
    @PostMapping
    public ResponseEntity<UsuarioDetalhes> criar(
            // Converte o JSON recebido em UsuarioForm e valida suas anotações.
            @RequestBody @Valid UsuarioForm novo) {
        UsuarioDetalhes detalhe = service.criar(novo);

        // Retorna HTTP 201 Created com os dados do usuário criado.
        return ResponseEntity.status(HttpStatus.CREATED).body(detalhe);
    }

    // Recebe GET /usuarios/{id} para consultar um usuário pelo ID.
    @GetMapping("{id}")
    public ResponseEntity<UsuarioDetalhes> obterDetalhes(
            @PathVariable("id") UUID id) {
        var result = service.obterDetalhes(id);

        // Retorna HTTP 200 OK com os detalhes encontrados.
        return ResponseEntity.ok(result);
    }

    // Recebe PUT /usuarios/{id} para atualizar os dados de um usuário.
    @PutMapping("{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable UUID id,
            @RequestBody UsuarioForm dadosAtualizacao) {
        service.atualizar(id, dadosAtualizacao);

        // Retorna HTTP 204 No Content: a operação deu certo e não há corpo.
        return ResponseEntity.noContent().build();
    }
}