package cl.nxiiio.reservafit.notificaciones.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import cl.nxiiio.reservafit.notificaciones.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

// Consumidor de Kafka que escucha el tópico usuarios.eventos y crea la notificación correspondiente.
@Component
@Slf4j
@RequiredArgsConstructor
public class UserEventsKafkaListener {

    private final NotificationService notificationService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "usuarios.eventos", groupId = "ms-notificaciones-group")
    public void onUserEvent(String payload) {
        try {
            UserEvent event = objectMapper.readValue(payload, UserEvent.class);
            notificationService.createFromUserEvent(event);
        } catch (Exception e) {
            log.error("Error procesando evento de Kafka en usuarios.eventos: payload={}", payload, e);
        }
    }
}
