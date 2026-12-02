package br.com.dsm.projeto_nuvem_2026_2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import br.com.dsm.projeto_nuvem_2026_2.model.EnumStatus;
import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.repository.InstanciaVirtualRepository;

@Service
public class CachingService {
	
	@Autowired
	private InstanciaVirtualRepository repIV;
	
	@Cacheable(value = "findByStatus")
	public List<InstanciaVirtual> findByStatus(EnumStatus status){
		return repIV.findByStatus(status);
	}
	
	@Cacheable(value = "findById", key = "#id")
	public Optional<InstanciaVirtual> findById(Long id){
		return repIV.findById(id);
	}
	
	@Cacheable(value = "findAll")
	public List<InstanciaVirtual> findAll(){
		return repIV.findAll();
	}
	
	@CacheEvict(value = {"findByStatus","findById","findAll"},
			allEntries = true)
	public void removerCache() {
		System.out.println("Limpando cache!");
	}

}
