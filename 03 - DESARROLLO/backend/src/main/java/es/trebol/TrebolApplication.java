package es.trebol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del backend de Trebol (API REST de la tienda online).
 */
@SpringBootApplication
public class TrebolApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrebolApplication.class, args);
    }
}
