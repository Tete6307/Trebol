package es.trebol;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import com.jayway.jsonpath.JsonPath;

import net.minidev.json.JSONArray;

/** SCRUM-25 (CRUD de productos con stock manual, filtros y paginación) y SCRUM-28. */
class ProductoApiTest extends PostgresTestBase {

    private int idCalzado;

    @BeforeEach
    void buscarCategoria() throws Exception {
        String json = mvc.perform(get("/api/categorias")).andReturn().getResponse().getContentAsString();
        JSONArray ids = JsonPath.read(json, "$[?(@.nombre == 'Calzado')].id");
        idCalzado = (Integer) ids.get(0);
    }

    private int crearProducto(String nombre, int stock) throws Exception {
        String cuerpo = """
                {"nombre":"%s","descripcion":"Prueba","precio":19.99,"stock":%d,
                 "categoriaId":%d,"tallas":["39","40"]}""".formatted(nombre, stock, idCalzado);
        String json = mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON).content(cuerpo))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(json, "$.id");
    }

    @Test
    void cicloCompletoConStockManual() throws Exception {
        int id = crearProducto("Bota de agua", 4);

        mvc.perform(get("/api/productos/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoriaNombre").value("Calzado"))
                .andExpect(jsonPath("$.disponible").value(true))
                .andExpect(jsonPath("$.tallas[0]").value("39"))
                .andExpect(jsonPath("$.precio").value(19.99));

        mvc.perform(put("/api/productos/" + id).contentType(MediaType.APPLICATION_JSON).content("""
                        {"nombre":"Bota de agua infantil","precio":15.50,"stock":2,
                         "categoriaId":%d,"tallas":["28"]}""".formatted(idCalzado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Bota de agua infantil"))
                .andExpect(jsonPath("$.tallas.length()").value(1));

        mvc.perform(patch("/api/productos/" + id + "/stock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"stock\":0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stock").value(0))
                .andExpect(jsonPath("$.disponible").value(false));

        mvc.perform(delete("/api/productos/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/productos/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void stockNegativoSeRechazaAlCrear() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON).content("""
                        {"nombre":"X","precio":1,"stock":-3,"categoriaId":%d}""".formatted(idCalzado)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.stock").value("El stock no puede ser negativo"));
    }

    @Test
    void stockNegativoSeRechazaAlActualizarStock() throws Exception {
        int id = crearProducto("Sandalia", 3);
        mvc.perform(patch("/api/productos/" + id + "/stock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"stock\":-1}"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/productos/" + id)).andExpect(jsonPath("$.stock").value(3));
    }

    @Test
    void validacionDeCamposObligatorios() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.nombre").exists())
                .andExpect(jsonPath("$.errores.precio").exists())
                .andExpect(jsonPath("$.errores.stock").exists())
                .andExpect(jsonPath("$.errores.categoriaId").exists());
    }

    @Test
    void categoriaInexistenteDevuelve404() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON).content("""
                        {"nombre":"X","precio":1,"stock":1,"categoriaId":999999}"""))
                .andExpect(status().isNotFound());
    }

    @Test
    void filtroPorCategoriaYDisponibilidad() throws Exception {
        mvc.perform(get("/api/productos").param("categoriaId", String.valueOf(idCalzado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contenido[*].categoriaNombre", everyItem(org.hamcrest.Matchers.is("Calzado"))));

        mvc.perform(get("/api/productos").param("disponible", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contenido[*].nombre", hasItem("Bata polar")))
                .andExpect(jsonPath("$.contenido[*].stock", everyItem(org.hamcrest.Matchers.is(0))));

        mvc.perform(get("/api/productos").param("disponible", "true"))
                .andExpect(jsonPath("$.contenido[*].stock", everyItem(greaterThan(0))));
    }

    @Test
    void paginacionYOrden() throws Exception {
        mvc.perform(get("/api/productos").param("page", "0").param("size", "3").param("sort", "precio,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contenido.length()").value(3))
                .andExpect(jsonPath("$.pagina").value(0))
                .andExpect(jsonPath("$.tamanio").value(3))
                .andExpect(jsonPath("$.totalPaginas", greaterThan(1)));
    }

    @Test
    void ordenarPorCampoInexistenteDevuelve400() throws Exception {
        mvc.perform(get("/api/productos").param("sort", "noExiste"))
                .andExpect(status().isBadRequest());
    }
}
