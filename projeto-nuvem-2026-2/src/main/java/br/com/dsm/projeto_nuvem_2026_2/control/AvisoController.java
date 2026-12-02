package br.com.dsm.projeto_nuvem_2026_2.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.record.Aviso;
import br.com.dsm.projeto_nuvem_2026_2.service.AvisoFeignService;
import br.com.dsm.projeto_nuvem_2026_2.service.AvisoService;

@RestController
@RequestMapping("/avisos")
public class AvisoController {
	
	@Autowired
	private AvisoService service;
	@Autowired
	private AvisoFeignService feignService;
	
	@GetMapping("/principal/{id}/rest")
	public Aviso buscarPorIDRest(@PathVariable Long id ) {
		return service.buscarAvisoRestClient(id);
	}
	
	@GetMapping("/principal/{id}/web")
	public Aviso buscarPorIDWeb(@PathVariable Long id) {
		return service.buscarAvisoWebClient(id);
	}
	
	@GetMapping("/principal/{id}/feign")
	public Aviso buscarPorIDFeign(@PathVariable Long id) {
		return feignService.retornarAvisoPorIdFeign(id);
	}
	
	
	
	
	
	
	

}
