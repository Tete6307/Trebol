package es.trebol.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.trebol.dto.PaginaResponse;
import es.trebol.dto.ProductoRequest;
import es.trebol.dto.ProductoResponse;
import es.trebol.entity.Categoria;
import es.trebol.entity.Producto;
import es.trebol.exception.ConflictoException;
import es.trebol.exception.RecursoNoEncontradoException;
import es.trebol.repository.ProductoRepository;
import es.trebol.repository.ProductoSpecs;

/**
 * Lógica de negocio de productos (SCRUM-25, SCRUM-64).
 * Regla de stock: el stock web es independiente del ERP, lo fija el administrador y nunca es negativo.
 */
@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaService categoriaService;

    public ProductoService(ProductoRepository productoRepository, CategoriaService categoriaService) {
        this.productoRepository = productoRepository;
        this.categoriaService = categoriaService;
    }

    public PaginaResponse<ProductoResponse> listar(Long categoriaId, Boolean disponible, Pageable pageable) {
        Specification<Producto> filtro = Specification.allOf(
                ProductoSpecs.deCategoria(categoriaId),
                ProductoSpecs.disponible(disponible));
        return PaginaResponse.de(productoRepository.findAll(filtro, pageable), ProductoResponse::de);
    }

    public ProductoResponse obtener(Long id) {
        return ProductoResponse.de(buscar(id));
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest req) {
        Categoria categoria = categoriaService.buscar(req.categoriaId());
        Producto producto = new Producto(req.nombre().trim(), limpiar(req.descripcion()), req.precio(),
                validarStock(req.stock()), categoria);
        producto.reemplazarTallas(normalizarTallas(req.tallas()));
        return ProductoResponse.de(productoRepository.save(producto));
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest req) {
        Producto producto = buscar(id);
        producto.setNombre(req.nombre().trim());
        producto.setDescripcion(limpiar(req.descripcion()));
        producto.setPrecio(req.precio());
        producto.setStock(validarStock(req.stock()));
        producto.setCategoria(categoriaService.buscar(req.categoriaId()));
        producto.reemplazarTallas(normalizarTallas(req.tallas()));
        return ProductoResponse.de(productoRepository.saveAndFlush(producto));
    }

    /** El administrador fija manualmente las unidades disponibles en la web. */
    @Transactional
    public ProductoResponse actualizarStock(Long id, Integer stock) {
        Producto producto = buscar(id);
        producto.setStock(validarStock(stock));
        return ProductoResponse.de(productoRepository.saveAndFlush(producto));
    }

    @Transactional
    public void eliminar(Long id) {
        productoRepository.delete(buscar(id));
        productoRepository.flush();
    }

    private Producto buscar(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con id " + id));
    }

    private static Integer validarStock(Integer stock) {
        if (stock == null || stock < 0) {
            throw new ConflictoException("El stock no puede ser negativo");
        }
        return stock;
    }

    private static Set<String> normalizarTallas(Set<String> tallas) {
        if (tallas == null) {
            return Set.of();
        }
        return tallas.stream()
                .filter(t -> t != null && !t.isBlank())
                .map(t -> t.trim().toUpperCase())
                .collect(Collectors.toSet());
    }

    private static String limpiar(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }
}
