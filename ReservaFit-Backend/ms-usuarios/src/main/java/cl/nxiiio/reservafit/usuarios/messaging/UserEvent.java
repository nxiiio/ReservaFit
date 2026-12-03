package cl.nxiiio.reservafit.usuarios.messaging;

import java.time.Instant;

import cl.nxiiio.reservafit.usuarios.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Evento que ms-usuarios publica en Kafka cuando un usuario se registra o completa su perfil.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEvent {

    public static final String USUARIO_REGISTRADO = "USUARIO_REGISTRADO";
    public static final String PERFIL_COMPLETADO = "PERFIL_COMPLETADO";

    private String eventType;
    private String userOid;
    private String name;
    private String email;
    private Instant occurredAt;

    public static UserEvent of(String eventType, Usuario user) {
        return new UserEvent(
                eventType,
                user.getMicrosoftOid(),
                user.getNombre(),
                user.getEmail(),
                Instant.now());
    }
}
