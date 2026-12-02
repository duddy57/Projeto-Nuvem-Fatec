package br.com.dsm.projeto_nuvem_2026_2.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.dsm.projeto_nuvem_2026_2.record.Aviso;

@FeignClient(name = "projeto-nuvem-avisos", url = "http://localhost:8081")
public interface AvisoFeignService {

	@GetMapping("/avisos/{id}")
	Aviso retornarAvisoPorIdFeign(@PathVariable Long id);
	
	
	
	
	
	
	
}
