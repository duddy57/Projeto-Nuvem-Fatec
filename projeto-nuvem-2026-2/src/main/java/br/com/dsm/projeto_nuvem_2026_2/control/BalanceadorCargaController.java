package br.com.dsm.projeto_nuvem_2026_2.control;

import java.text.DecimalFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.model.InstanciaVirtual;
import br.com.dsm.projeto_nuvem_2026_2.service.BalanceadorCargaService;

@RestController
@RequestMapping("/balanceador")
public class BalanceadorCargaController {

	@Autowired
	private BalanceadorCargaService service;
	
	@GetMapping
	public String balancearCargaEntreIVs() {
	
		InstanciaVirtual iv = service.balancearCarga();
		
		if(iv == null) {
			return "Não existem instâncias ativas neste momento";
		} else {
			return "Seguem os dados da instância que acabou "
		+ "de receber uma nova requisição:\n"
		+ "Nome: " + iv.getNome() + "\n"
		+ "Elasticidade custo/hora: R$ " 
		+  new DecimalFormat("#.##").format(iv.getCustoHora()) + "\n"
		+ "Quantidade atual de requisições: " + iv.getQtdAtualRequisicoes();
		}
		
	}
	
	
	
	
	
}
