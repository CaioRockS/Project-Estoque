package com.github.CaioRockS.estoque_api.dominio.usuario;

import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioDetalhes;
import com.github.CaioRockS.estoque_api.dominio.usuario.dto.UsuarioForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public ResponseEntity<UsuarioDetalhes> criar(
            @RequestBody @Valid UsuarioForm novo){
        UsuarioDetalhes detalhe = service.criar(novo);
        return ResponseEntity.status(HttpStatus.CREATED).body(detalhe);
    }
}
