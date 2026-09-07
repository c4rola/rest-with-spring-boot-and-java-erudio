package br.com.c4rola;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Startup {

	public static void main(String[] args) {

		SpringApplication.run(Startup.class, args); //faz o Spring Boot iniciar o servidor web e carregar o contexto da aplicação.
	}

}
