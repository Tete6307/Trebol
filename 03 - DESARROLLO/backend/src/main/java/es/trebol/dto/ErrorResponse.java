package es.trebol.dto;

import java.time.LocalDateTime;
import java.util.Map;

/** Formato común de los errores de la API (SCRUM-28). */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String mensaje,
        String ruta,
        Map<String, String> errores) {
}
