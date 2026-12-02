package br.com.dsm.projeto_nuvem_eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ProjetoNuvemEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoNuvemEurekaServerApplication.class, args);
	}

}
