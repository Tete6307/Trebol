package es.trebol.repository;

import org.springframework.data.jpa.domain.Specification;

import es.trebol.entity.Producto;

/** Filtros dinámicos del listado de productos. */
public final class ProductoSpecs {

    private ProductoSpecs() {
    }

    /** Filtra por categoría; sin filtro si {@code categoriaId} es null. */
    public static Specification<Producto> deCategoria(Long categoriaId) {
        return (root, query, cb) -> categoriaId == null
                ? null
                : cb.equal(root.get("categoria").get("id"), categoriaId);
    }

    /** true: solo con stock; false: solo agotados; null: todos. */
    public static Specification<Producto> disponible(Boolean disponible) {
        return (root, query, cb) -> {
            if (disponible == null) {
                return null;
            }
            return disponible
                    ? cb.greaterThan(root.get("stock"), 0)
                    : cb.equal(root.get("stock"), 0);
        };
    }
}
