
package com.metrica.inventario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdNot(String codigo, Long id);

    @Query("SELECT p FROM Producto p WHERE " +
            "(:busqueda = '' OR " +
            "LOWER(p.codigo) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR " +
            "LOWER(p.nombre) LIKE LOWER(CONCAT('%', :busqueda, '%'))) " +
            "AND (:categoria = '' OR p.categoria = :categoria) " +
            "ORDER BY p.id ASC")
    List<Producto> buscarProductos(
            @Param("busqueda") String busqueda,
            @Param("categoria") String categoria);

}
