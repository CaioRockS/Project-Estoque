package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.common.exceptions.RegistroNaoEncontradoException;
import com.github.CaioRockS.estoque_api.common.exceptions.ValidationException;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import com.github.CaioRockS.estoque_api.dominio.usuario.mapper.UsuarioMapper;
import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;

// Marca a classe como serviço gerenciado pelo Spring.
@Service
public class UsuarioService {

    // Dependências usadas pelo serviço; o Spring as injeta.
    @Autowired
    private UsuarioValidator validator;

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private UsuarioMapper mapper;

    // Valida e cadastra um usuário, depois converte a entidade para a resposta.
    public UsuarioDetalhes criar(UsuarioForm form) {
        var result = validator.validar(form);

        // Se a validação encontrou problemas, interrompe o cadastro.
        if (result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        // Converte os dados recebidos para a entidade que será salva.
        UsuarioEntity entity = mapper.toEntity(form);
        repository.save(entity);

        // Converte a entidade para o formato devolvido pela API.
        return mapper.toDetalhes(entity);
    }

    // Busca um usuário pelo ID e converte o resultado para UsuarioDetalhes.
    public UsuarioDetalhes obterDetalhes(UUID id) {
        return repository.findById(id)
                .map(mapper::toDetalhes)
                // Se o ID não existir, lança a exceção de registro não encontrado.
                .orElseThrow(() -> new RegistroNaoEncontradoException());
    }

    // Executa a atualização dentro de uma transação do banco.
    @Transactional
    public void atualizar(UUID id, UsuarioForm dadosAtualizacao) {
        // Procura a entidade existente ou interrompe se não encontrar.
        var entity = repository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontradoException());

        // Valida os dados que serão aplicados.
        var result = validator.validar(dadosAtualizacao);

        if (result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        // Copia os dados do formulário para a entidade encontrada.
        mapper.update(entity, dadosAtualizacao);
    }
}