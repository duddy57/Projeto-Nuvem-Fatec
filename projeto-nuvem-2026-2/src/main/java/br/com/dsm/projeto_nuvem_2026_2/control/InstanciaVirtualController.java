package br.com.dsm.projeto_nuvem_2026_2.control;

import java.text.DecimalFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.service.InstanciaVirtualService;

@RestController
@RequestMapping("/iv")
public class InstanciaVirtualController {
	
	@Autowired
	private InstanciaVirtualService service;
	
	@GetMapping("/todas")
	public List<InstanciaVirtual> buscarTodasIVs(){
		return service.buscarTodasIVs();
	}
	
	@PostMapping("/nova")
	public InstanciaVirtual criarIV(@RequestBody InstanciaVirtual iv) {
		return service.criar(iv);
	}
	
	@PatchMapping("/{id}/ativar")
	public String ativarIV(@PathVariable Long id) {
		return service.ativarIV(id);
	}
	 
	@PatchMapping("/{id}/inativar")
	public String inativarIV(@PathVariable Long id) {
		return service.inativarIV(id);
	}
	
	@PostMapping("/valor")
	public String 
	verificarValorElasticidadeCustoHora
	(@RequestBody InstanciaVirtual iv) {
		String retorno = "Com base nas configurações informadas "
				+ "(núcleos na CPU, memória RAM e disco),"
				+ " o valor da elasticidade custo/hora é R$ " 
				+ new DecimalFormat("#.##")
				.format(service.calcularElasticidadeCustoHora(iv)); 
		return retorno;
	}
	
}
