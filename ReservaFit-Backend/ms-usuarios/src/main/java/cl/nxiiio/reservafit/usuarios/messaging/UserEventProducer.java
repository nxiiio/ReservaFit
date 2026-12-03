package cl.nxiiio.reservafit.usuarios.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

// Productor de Kafka para el tópico usuarios.eventos.
// Usa el microsoftOid como clave (key) para que todos los eventos de un mismo usuario
// caigan en la misma partición y mantengan su orden.
@Component
@Slf4j
@RequiredArgsConstructor
public class UserEventProducer {

    public static final String TOPIC = "usuarios.eventos";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publish(UserEvent event) {
        try {
            String json = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(TOPIC, event.getUserOid(), json);
            log.info("Evento Kafka enviado a {}: tipo={} user={}", TOPIC, event.getEventType(), event.getUserOid());
        } catch (Exception e) {
            // El usuario ya quedó guardado en MySQL; no bloqueamos el login/perfil si Kafka falla
            log.error("No se pudo enviar evento {} a Kafka para user={}", event.getEventType(), event.getUserOid(), e);
        }
    }
}
