package com.github.CaioRockS.estoque_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Marca esta classe como ponto de entrada e configuração principal do Spring Boot.
@SpringBootApplication
public class EstoqueApiApplication {

	// Inicia a aplicação e o servidor configurado pelo Spring Boot.
	public static void main(String[] args) {
		SpringApplication.run(EstoqueApiApplication.class, args);
	}
}