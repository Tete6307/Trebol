package es.trebol.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import es.trebol.entity.Producto;

/** Producto devuelto por la API. {@code disponible} es true si hay stock. */
public record ProductoResponse(
        Long id,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer stock,
        boolean disponible,
        Long categoriaId,
        String categoriaNombre,
        List<String> tallas,
        LocalDateTime fechaAlta) {

    public static ProductoResponse de(Producto p) {
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                p.getStock() > 0,
                p.getCategoria().getId(),
                p.getCategoria().getNombre(),
                p.getTallas().stream().sorted().toList(),
                p.getFechaAlta());
    }
}
