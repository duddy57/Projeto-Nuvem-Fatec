package br.com.dsm.projeto_nuvem_2026_2.mensageria;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumidor {
	
	@KafkaListener(topics = KafkaProdutor.TOPICO,
			groupId = "fatec-dsm-2026-2")
	public void captarMensagem(String mensagem) {
		System.out.println("Captando Mensagem: " + mensagem);
	}

}
