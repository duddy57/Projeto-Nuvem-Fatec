package br.com.dsm.projeto_nuvem_2026_2.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import br.com.dsm.projeto_nuvem_2026_2.repository.InstanciaVirtualRepository;

@Component
public class ExercicioScheduler {
	
	private Integer limiar = 10;
	
	@Autowired
	private InstanciaVirtualRepository repIV;
	
	//@Scheduled(fixedRate = 1500)
	public void executar() {
		if(repIV.limiar(limiar).size() > 0)
		System.out.println("Atenção!!! Limiar atingido!!!");
	}

}
