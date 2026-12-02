package br.com.fatecmaua.projeto_nuvem_avisos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
@ComponentScan
@EntityScan
@SpringBootApplication
public class ProjetoNuvemAvisosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoNuvemAvisosApplication.class, args);
	}

}
