package br.com.dsm.projeto_nuvem_2026_2.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.mensageria.KafkaProdutor;

@RestController
@RequestMapping("/kafka")
public class KafkaController {
	
	@Autowired
	private KafkaProdutor produtor;
	
	@PostMapping("/enviar")
	public void enviarMensagemViaKafka(@RequestParam(name = "mensagem") String mensagem) {
		produtor.enviarMensagem(mensagem);
	}

}
