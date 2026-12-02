package br.com.dsm.projeto_nuvem_2026_2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.dsm.projeto_nuvem_2026_2.model.EnumStatus;
import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.repository.InstanciaVirtualRepository;

@Service
public class InstanciaVirtualService {
	
	private Double PESO_CPU = 0.4;
	private Double PESO_RAM = 0.21;
	private Double PESO_DISCO = 0.05;
	
	@Autowired
	private InstanciaVirtualRepository repIV;
	@Autowired
	private CachingService cacheIV;
	
	//Criar
	public InstanciaVirtual criar(InstanciaVirtual iv) {
		iv.setStatus(EnumStatus.ATIVA);
		iv.setCustoHora(calcularElasticidadeCustoHora(iv));
		repIV.save(iv);
		cacheIV.removerCache();
		return iv;		
	}
	
	public InstanciaVirtual buscarPorId(Long id) {
		
		Optional<InstanciaVirtual> op = cacheIV.findById(id);
		
		if(op.isPresent()) {
			return op.get();
		} else {
			return null;
		}
		
	}
	
	
	//Ativar
	public String ativarIV(Long id) {
		
		InstanciaVirtual iv = buscarPorId(id);
		
		if(iv != null && iv.getStatus() != EnumStatus.ATIVA) {
			iv.setStatus(EnumStatus.ATIVA);
			iv.setCustoHora(calcularElasticidadeCustoHora(iv));
			repIV.save(iv);
			cacheIV.removerCache();
			return "A instância virtual " + iv.getNome() 
			     + " recebeu o status de " 
			     + EnumStatus.ATIVA.getDescricao();			
		} else {
			return "Instância inexistente ou já se encontra ativa";
		}
		
	}
	
	//Inativar
	public String inativarIV(Long id) {
		
		InstanciaVirtual iv = buscarPorId(id);
		
		if(iv != null && iv.getStatus() != EnumStatus.DESATIVADA) {
			iv.setStatus(EnumStatus.DESATIVADA);
			iv.setCustoHora(calcularElasticidadeCustoHora(iv));
			repIV.save(iv);
			cacheIV.removerCache();
			return "A instância virtual " + iv.getNome() 
			     + " recebeu o status de " 
			     + EnumStatus.DESATIVADA.getDescricao();			
		} else {
			return "Instância inexistente ou já se encontra desativada";
		}
		
	}
	
	
	//Calcular custo hora de elasticidade
	public Double calcularElasticidadeCustoHora(InstanciaVirtual iv) {
		return (iv.getQtdCPU() * PESO_CPU) + 
			   (iv.getQtdMemRAM() * PESO_RAM) +
		       (iv.getTotalDisco() * PESO_DISCO);
	}
	
	//Buscar todas as IVs
	public List<InstanciaVirtual> buscarTodasIVs(){
		return repIV.findAll();
	}
	
	
	
	
	
	

}
