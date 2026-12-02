 # Projeto Nuvem - Fatec

Esse projeto foi desenvolvido junto às aulas ministradas pelo Professor Rennan (Fatec / DSM), com o foco de entender como os sistemas de nuvem consolidados funcionam por baixo dos panos na prática, utilizando Java e o ecossistema Spring Boot / Spring Cloud.

## Tópicos aprendidos

- **Load Balancer (Balanceamento de Carga):** implementação de um balanceador de carga com estratégia *Round Robin* para distribuir requisições entre as instâncias ativas, contabilizando a carga atual e atualizando o custo/hora em tempo real.
- **Criação de instâncias virtuais e cálculo de valores (elasticidade):** modelagem de instâncias com CPU, memória RAM, disco, sistema operacional e ciclo de vida (ativação/inativação), além do cálculo dinâmico de custo/hora baseado no peso de cada recurso.
- **Cache em memória (`Spring Cache`):** uso de `@Cacheable` para acelerar consultas frequentes (por ID, status ou listagem completa) e `@CacheEvict` para invalidação do cache quando os dados mudam, com endpoints dedicados para comparar consultas com e sem
cache.
- **Monitoramento e agendamento de tarefas (`@Scheduled`):** rotina agendada para monitorar o limiar de requisições das instâncias virtuais e emitir alertas quando o limite configurado é atingido.
- **Arquitetura de Microsserviços e Service Discovery (`Netflix Eureka`):** separação de responsabilidades entre o serviço principal e um microsserviço de avisos/alertas de infraestrutura, ambos registrados em um servidor Eureka.
- **Comunicação síncrona entre microsserviços:** consumo da API de avisos utilizando três abordagens diferentes do ecossistema Spring: **RestClient**, **WebClient** (WebFlux) e **OpenFeign**.
- **Mensageria assíncrona com Apache Kafka:** configuração de produtor (`KafkaTemplate`), consumidor (`@KafkaListener`), tópico e grupo de consumidores para envio e leitura desacoplada de mensagens.
- **Mensageria assíncrona com RabbitMQ (AMQP):** configuração de fila durável, *Direct Exchange*, *routing key* e *binding*, com produtor (`RabbitTemplate`) e consumidor (`@RabbitListener`)

## Estrutura do repositóri
- `projeto-nuvem-eureka-server` — Servidor de descoberta de serviços (Eureka Server, porta `8761`).
- `projeto-nuvem-avisos` — Microsserviço de alertas/avisos de infraestrutura (porta `8081`).
- `projeto-nuvem-2026-2` — Aplicação principal com gestão de instâncias, balanceador, cache, scheduler, clientes HTTP e mensageria (porta `8080`)

## Tecnologias utilizada
- Java 17 & Maven
- Spring Boot & Spring Data JPA (banco em memória H2)
- Spring Cloud (Netflix Eureka, OpenFeign, LoadBalancer)
- Spring Cache & Spring Scheduling
- Spring WebFlux (WebClient) & RestClient
- Apache Kafka & RabbitMQ
