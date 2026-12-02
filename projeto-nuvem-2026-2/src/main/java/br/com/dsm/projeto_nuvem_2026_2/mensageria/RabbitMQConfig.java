package br.com.dsm.projeto_nuvem_2026_2.mensageria;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
	
	public static final String FILA = "DSM-2026-2-FILA";
	public static final String ROTEADOR = "DSM-2026-2-ROTEADOR";
	public static final String CHAVE_ROTA = "DSM-2026-2-CHAVE";
	
	@Bean
	Queue fila() {
		Queue fila = new Queue(FILA,true);
		return fila;
	}
	
	@Bean
	DirectExchange roteador() {
		DirectExchange roteador = new DirectExchange(ROTEADOR);
		return roteador;
	}
	
	@Bean
	Binding conferencia(Queue fila, DirectExchange roteador) {
		return BindingBuilder.bind(fila).to(roteador).with(CHAVE_ROTA);
	}

}
