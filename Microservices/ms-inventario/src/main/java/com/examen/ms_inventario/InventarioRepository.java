package com.examen.ms_inventario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {

    List<Inventario> findByProductoId(Integer productoId);

    List<Inventario> findByUbicacionId(Integer ubicacionId);

    boolean existsByProductoIdAndUbicacionId(Integer productoId, Integer ubicacionId);
}
