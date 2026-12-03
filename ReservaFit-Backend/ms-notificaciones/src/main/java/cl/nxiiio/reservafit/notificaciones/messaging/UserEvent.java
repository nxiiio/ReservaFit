package cl.nxiiio.reservafit.notificaciones.messaging;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Representa el evento JSON enviado por ms-usuarios al tópico usuarios.eventos.
@Getter
@Setter
@NoArgsConstructor
public class UserEvent {

    private String eventType;
    private String userOid;
    private String name;
    private String email;
    private Instant occurredAt;
}
