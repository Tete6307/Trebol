package es.trebol.controller;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint de comprobación: el servicio responde y la base de datos está conectada (SCRUM-59). */
@RestController
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        boolean bdConectada;
        try (Connection conexion = dataSource.getConnection()) {
            bdConectada = conexion.isValid(2);
            cuerpo.put("baseDatos", bdConectada ? "CONECTADA" : "SIN_CONEXION");
            cuerpo.put("motor", conexion.getMetaData().getDatabaseProductName() + " "
                    + conexion.getMetaData().getDatabaseProductVersion());
        } catch (Exception e) {
            bdConectada = false;
            cuerpo.put("baseDatos", "SIN_CONEXION");
        }
        cuerpo.put("estado", bdConectada ? "OK" : "ERROR");
        cuerpo.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(bdConectada ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE).body(cuerpo);
    }
}
