package es.trebol;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import com.jayway.jsonpath.JsonPath;

/** SCRUM-24 (CRUD de categorías) y SCRUM-28 (validación y errores). */
class CategoriaApiTest extends PostgresTestBase {

    @Test
    void cicloCompletoCrearLeerEditarBorrar() throws Exception {
        String json = mvc.perform(post("/api/categorias").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Lencería\",\"descripcion\":\"Ropa interior\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.nombre").value("Lencería"))
                .andReturn().getResponse().getContentAsString();
        int id = JsonPath.read(json, "$.id");

        mvc.perform(get("/api/categorias/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descripcion").value("Ropa interior"));

        mvc.perform(put("/api/categorias/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Lencería y baño\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Lencería y baño"));

        mvc.perform(delete("/api/categorias/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/categorias/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void listarDevuelveLasCategorias() throws Exception {
        mvc.perform(get("/api/categorias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(3)));
    }

    @Test
    void nombreDuplicadoDevuelve409() throws Exception {
        mvc.perform(post("/api/categorias").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"  calzado \"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.ruta").value("/api/categorias"));
    }

    @Test
    void renombrarAUnNombreExistenteDevuelve409() throws Exception {
        String json = mvc.perform(post("/api/categorias").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Complementos\"}"))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        int id = JsonPath.read(json, "$.id");
        mvc.perform(put("/api/categorias/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Ropa\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    void nombreVacioDevuelve400ConDetalleDelCampo() throws Exception {
        mvc.perform(post("/api/categorias").contentType(MediaType.APPLICATION_JSON).content("{\"nombre\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.nombre").value("El nombre es obligatorio"));
    }

    @Test
    void jsonMalFormadoDevuelve400() throws Exception {
        mvc.perform(post("/api/categorias").contentType(MediaType.APPLICATION_JSON).content("{nombre:"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").value("El cuerpo de la petición no es un JSON válido"));
    }

    @Test
    void categoriaInexistenteDevuelve404() throws Exception {
        mvc.perform(get("/api/categorias/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensaje").value("No existe la categoría con id 999999"));
    }

    @Test
    void idNoNumericoDevuelve400() throws Exception {
        mvc.perform(get("/api/categorias/abc")).andExpect(status().isBadRequest());
    }

    @Test
    void noSeBorraUnaCategoriaConProductos() throws Exception {
        String json = mvc.perform(get("/api/categorias")).andReturn().getResponse().getContentAsString();
        net.minidev.json.JSONArray ids = JsonPath.read(json, "$[?(@.nombre == 'Ropa')].id");
        int idRopa = (Integer) ids.get(0);
        mvc.perform(delete("/api/categorias/" + idRopa))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.mensaje").value(
                        "No se puede borrar la categoría porque tiene productos asociados"));
    }
}
