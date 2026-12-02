package br.com.dsm.projeto_nuvem_2026_2.control;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.model.EnumStatus;
import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.repository.InstanciaVirtualRepository;
import br.com.dsm.projeto_nuvem_2026_2.service.CachingService;
import br.com.dsm.projeto_nuvem_2026_2.service.InstanciaVirtualService;

@RestController
@RequestMapping("/caching_test")
public class CachingTestController {
	
	@Autowired
	private CachingService cacheIV;
	@Autowired
	private InstanciaVirtualService serviceIV;
	@Autowired
	private InstanciaVirtualRepository repIV;
	
	@GetMapping("/busca_por_status_cacheable")
	public List<InstanciaVirtual> buscarPorStatusCacheable(
			@RequestParam(name = "status") EnumStatus status){
		return cacheIV.findByStatus(status);
	}
	
	@GetMapping("/{id}/cacheable")
	public InstanciaVirtual buscarPorIDCacheable(@PathVariable Long id) {
		return cacheIV.findById(id).orElse(null);	
	}
	
	@GetMapping("/todas_cacheable")
	public List<InstanciaVirtual> buscarTodasCacheable(){
		return cacheIV.findAll();
	}
	
	////////////////////////////////////
	
	@GetMapping("/buscar_por_status")
	public List<InstanciaVirtual> buscarPorStatus(
			@RequestParam(name = "status") EnumStatus status){
		return repIV.findByStatus(status);
	}
	
	@GetMapping("/{id}")
	public InstanciaVirtual buscarPorID(@PathVariable Long id) {
		return serviceIV.buscarPorId(id);
	}
	
	@GetMapping("/todas")
	public List<InstanciaVirtual> buscarTodas(){
		return serviceIV.buscarTodasIVs();
	}
	
	
	
	
	
	
	
	
	
	
	

}
