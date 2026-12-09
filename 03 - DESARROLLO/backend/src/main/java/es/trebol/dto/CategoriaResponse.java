package es.trebol.dto;

import es.trebol.entity.Categoria;

/** Categoría devuelta por la API. */
public record CategoriaResponse(Long id, String nombre, String descripcion) {

    public static CategoriaResponse de(Categoria c) {
        return new CategoriaResponse(c.getId(), c.getNombre(), c.getDescripcion());
    }
}
