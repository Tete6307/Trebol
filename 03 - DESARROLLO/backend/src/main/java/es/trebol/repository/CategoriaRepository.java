package es.trebol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.trebol.entity.Categoria;

/** Acceso a datos de categorías (Spring Data JPA; sustituye a la capa DAO). */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
