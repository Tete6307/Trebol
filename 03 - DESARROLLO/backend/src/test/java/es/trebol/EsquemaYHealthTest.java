package es.trebol;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

/** SCRUM-15/58/59 (arranque, conexión y /health) y SCRUM-19 (scripts SQL y restricciones). */
class EsquemaYHealthTest extends PostgresTestBase {

    @Autowired
    DataSource dataSource;

    @Test
    void healthRespondeOkYBaseDeDatosConectada() throws Exception {
        mvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("OK"))
                .andExpect(jsonPath("$.baseDatos").value("CONECTADA"))
                .andExpect(jsonPath("$.motor", containsString("PostgreSQL")));
    }

    @Test
    void losScriptsCreanLasTablasDelModelo() throws Exception {
        try (Connection c = dataSource.getConnection(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT count(*) FROM information_schema.tables WHERE table_schema = 'public' AND table_name IN "
                             + "('categoria','producto','producto_talla','imagen_producto','cliente',"
                             + "'direccion_envio','pedido','linea_pedido','usuario_admin')")) {
            rs.next();
            assertThat(rs.getInt(1)).isEqualTo(9);
        }
    }

    @Test
    void datosDeEjemploCargados() throws Exception {
        mvc.perform(get("/api/categorias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].nombre", hasItems("Ropa", "Calzado", "Textil hogar")));
    }

    @Test
    void laBaseDeDatosRechazaStockNegativo() {
        assertThatThrownBy(() -> ejecutar("UPDATE producto SET stock = -1 WHERE nombre = 'Camiseta básica'"))
                .isInstanceOf(SQLException.class)
                .hasMessageContaining("ck_producto_stock");
    }

    @Test
    void laBaseDeDatosRechazaCategoriaDuplicadaIgnorandoMayusculas() {
        // "Ropa" ya existe en los datos de ejemplo
        assertThatThrownBy(() -> ejecutar("INSERT INTO categoria (nombre) VALUES ('ROPA')"))
                .isInstanceOf(SQLException.class)
                .hasMessageContaining("uk_categoria_nombre");
        assertThatThrownBy(() -> ejecutar("INSERT INTO categoria (nombre) VALUES ('ropa')"))
                .isInstanceOf(SQLException.class)
                .hasMessageContaining("uk_categoria_nombre");
    }

    @Test
    void laBaseDeDatosRechazaEstadoDePedidoDesconocido() {
        assertThatThrownBy(() -> ejecutar(
                "INSERT INTO cliente (nombre, email) VALUES ('Prueba', 'estado@test.local');"
                        + "INSERT INTO direccion_envio (cliente_id, direccion, codigo_postal, localidad, provincia) "
                        + "VALUES (currval('cliente_id_seq'), 'Calle 1', '14960', 'Rute', 'Córdoba');"
                        + "INSERT INTO pedido (cliente_id, direccion_envio_id, estado) "
                        + "VALUES (currval('cliente_id_seq'), currval('direccion_envio_id_seq'), 'PERDIDO')"))
                .isInstanceOf(SQLException.class)
                .hasMessageContaining("ck_pedido_estado");
    }

    private void ejecutar(String sql) throws SQLException {
        try (Connection c = dataSource.getConnection(); Statement st = c.createStatement()) {
            c.setAutoCommit(false);
            try {
                st.execute(sql);
            } finally {
                c.rollback();
                c.setAutoCommit(true);
            }
        }
    }
}
