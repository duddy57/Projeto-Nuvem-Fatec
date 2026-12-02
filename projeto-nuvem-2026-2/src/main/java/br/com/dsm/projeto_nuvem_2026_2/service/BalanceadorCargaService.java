package br.com.dsm.projeto_nuvem_2026_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.dsm.projeto_nuvem_2026_2.model.EnumStatus;
import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.repository.InstanciaVirtualRepository;

@Service
public class BalanceadorCargaService {

	@Autowired
	private InstanciaVirtualRepository repIV;
	@Autowired
	private InstanciaVirtualService service;
	
	private int iterador = 0;	
	
	public InstanciaVirtual balancearCarga() {
		
		List<InstanciaVirtual> lista_ativas = 
		repIV.findByStatus(EnumStatus.ATIVA);
		
		if(lista_ativas.isEmpty()) {
			return null;
		}
		
		if(iterador >= lista_ativas.size()) {
			iterador = 0;
		}
		
		InstanciaVirtual iv = lista_ativas.get(iterador);
		
		if(iv.getQtdAtualRequisicoes() == null) {
			iv.setQtdAtualRequisicoes(0);
		}
		
		iv.setQtdAtualRequisicoes(iv.getQtdAtualRequisicoes() + 1);
		iv.setCustoHora(service.calcularElasticidadeCustoHora(iv));
		
		repIV.save(iv);
		
		iterador++;
		
		return iv;		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
