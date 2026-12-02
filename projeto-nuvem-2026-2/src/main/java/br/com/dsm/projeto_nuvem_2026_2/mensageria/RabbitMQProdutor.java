package br.com.dsm.projeto_nuvem_2026_2.mensageria;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProdutor {
	
	@Autowired
	private RabbitTemplate produtor;
	
	public void enviarMensagem(String mensagem) {
		produtor.convertAndSend(RabbitMQConfig.ROTEADOR,RabbitMQConfig.CHAVE_ROTA,mensagem);
		System.out.println("Enviando mensagem (via RabbitMQ): " + mensagem);
	}

}
