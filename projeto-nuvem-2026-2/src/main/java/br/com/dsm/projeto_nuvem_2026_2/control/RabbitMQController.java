package br.com.dsm.projeto_nuvem_2026_2.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.dsm.projeto_nuvem_2026_2.mensageria.RabbitMQProdutor;

@RestController
@RequestMapping("/rabbit")
public class RabbitMQController {
	
	@Autowired
	private RabbitMQProdutor produtor;
	
	@PostMapping("/enviar")
	public void enviarMensagemViaRabbitMQ(@RequestParam("mensagem") String mensagem) {
		produtor.enviarMensagem(mensagem);
	}

}
