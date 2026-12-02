package br.com.dsm.projeto_nuvem_2026_2.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

import br.com.dsm.projeto_nuvem_2026_2.record.Aviso;

@Service
public class AvisoService {
	
	private final RestClient restClient;
	private final WebClient webClient;
	private final String baseUrl = "http://localhost:8081";
	
	public AvisoService() {
		this.restClient = RestClient.builder()
				.baseUrl(baseUrl).build();
		this.webClient = WebClient.builder()
				.baseUrl(baseUrl).build();
	}
	
	public Aviso buscarAvisoRestClient(Long id) {
		
		return this.restClient.get().uri("/avisos/{id}",id)
				.retrieve().body(Aviso.class);
		
	}
	
	public Aviso buscarAvisoWebClient(Long id) {
		
		return this.webClient.get().uri("/avisos/{id}",id)
				.retrieve().bodyToMono(Aviso.class).block();
		
	}
	
	
	
	
	
	
	
	

}
