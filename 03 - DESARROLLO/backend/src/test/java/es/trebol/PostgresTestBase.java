package es.trebol;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import io.zonky.test.db.postgres.embedded.EmbeddedPostgres;

/**
 * Base de las pruebas de integración: arranca un PostgreSQL real embebido (sin Docker),
 * ejecuta los mismos scripts SQL que usa el contenedor y levanta la aplicación completa.
 */
@SpringBootTest
@ActiveProfiles("test")
public abstract class PostgresTestBase {

    /** Scripts del proyecto, relativos a la carpeta del backend. */
    static final Path SCRIPTS = Path.of("..", "..", "04 - BASE DE DATOS", "scripts");

    static final EmbeddedPostgres POSTGRES = iniciar();

    private static EmbeddedPostgres iniciar() {
        try {
            EmbeddedPostgres pg = EmbeddedPostgres.builder().start();
            try (Connection c = pg.getPostgresDatabase().getConnection(); Statement st = c.createStatement()) {
                st.execute(leer("01_esquema.sql"));
                st.execute(leer("02_datos_ejemplo.sql"));
            }
            return pg;
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo preparar PostgreSQL embebido", e);
        }
    }

    static String leer(String fichero) {
        try {
            return Files.readString(SCRIPTS.resolve(fichero), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @DynamicPropertySource
    static void propiedades(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> POSTGRES.getJdbcUrl("postgres", "postgres"));
        registry.add("spring.datasource.username", () -> "postgres");
        registry.add("spring.datasource.password", () -> "postgres");
    }

    @Autowired
    WebApplicationContext context;

    protected MockMvc mvc;

    @BeforeEach
    void prepararMockMvc() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }
}
