package br.com.dsm.projeto_nuvem_2026_2.mensageria;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQConsumidor {

	@RabbitListener(queues = RabbitMQConfig.FILA)
	public void consumirMensagem(String mensagem) {
		System.out.println("Consumindo mensagem (via RabbitMQ): " + mensagem);
	}
	
}
