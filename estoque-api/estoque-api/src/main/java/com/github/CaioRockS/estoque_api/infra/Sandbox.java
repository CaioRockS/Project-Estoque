//package com.github.CaioRockS.estoque_api.infra;
//
//import com.github.CaioRockS.estoque_api.dominio.usuario.UsuarioRepository;
//import com.github.CaioRockS.estoque_api.dominio.usuario.model.TipoUsuario;
//import com.github.CaioRockS.estoque_api.dominio.usuario.model.UsuarioEntity;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//public class Sandbox implements CommandLineRunner {
//
//    @Autowired
//    private UsuarioRepository repository;
//
//    public void salvarUsuario(){
//        UsuarioEntity usuario = new UsuarioEntity();
//        usuario.setNome("Fulano");
//        usuario.setTipo(TipoUsuario.ADMINSTRADOR);
//
//        repository.save(usuario);
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        salvarUsuario();
//
//    }
//}
