package br.com.dsm.projeto_nuvem_2026_2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.dsm.projeto_nuvem_2026_2.model.EnumStatus;
import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;

public interface InstanciaVirtualRepository extends 
JpaRepository<InstanciaVirtual,Long> {
	
	//Manual
	@Query("from InstanciaVirtual iv where iv.status = :status")
	List<InstanciaVirtual> buscarPorStatus(EnumStatus status);
	
	//Automática
	List<InstanciaVirtual> findByStatus(EnumStatus status);
	
	@Query("from InstanciaVirtual iv where "
			+ "iv.qtdAtualRequisicoes >= :limiar")
	List<InstanciaVirtual> limiar(Integer limiar);
	
	

}
