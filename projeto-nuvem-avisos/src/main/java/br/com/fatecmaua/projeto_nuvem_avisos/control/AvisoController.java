package br.com.fatecmaua.projeto_nuvem_avisos.control;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fatecmaua.projeto_nuvem_avisos.record.Aviso;

@RestController
@RequestMapping("/avisos")
public class AvisoController {

	private final List<Aviso> avisos = List.of(
			new Aviso(1L,"Agente inativo","Média"),
			new Aviso(2L,"Memória em disco sendo excedida","Grave"),
			new Aviso(3L,"Memória RAM sendo excedida","Grave"),
			new Aviso(4L,"Banco de dados inoperante","Muito grave"),
			new Aviso(5L,"Serviço de e-mails inoperante","Média")
			);
	
	@GetMapping("/{id}")
	public Aviso buscarPorId(@PathVariable Long id) {
		return avisos.stream()
				.filter(aviso -> aviso.id().equals(id))
				.findFirst().orElse(null);
	}
	
}
