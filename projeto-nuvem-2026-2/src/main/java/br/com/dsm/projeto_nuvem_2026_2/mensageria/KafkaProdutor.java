package br.com.dsm.projeto_nuvem_2026_2.mensageria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProdutor {
	
	public static final String TOPICO = "Fatec-Topico";
	
	@Autowired
	public KafkaTemplate<String,String> produtor;
	
	public void enviarMensagem(String mensagem) {
		produtor.send(TOPICO,mensagem);
		System.out.println("Enviando mensagem: " + mensagem);
	}

}
