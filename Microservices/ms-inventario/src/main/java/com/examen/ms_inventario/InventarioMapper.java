package com.examen.ms_inventario;

import com.examen.ms_inventario.Ubicacion.ProductResponse;
import com.examen.ms_inventario.Ubicacion.UbicacionResponse;
import org.springframework.stereotype.Service;

@Service
public class InventarioMapper {

    public InventarioResponse toInventarioResponse(
            Inventario inventario,
            ProductResponse producto,
            UbicacionResponse ubicacion) {

        return new InventarioResponse(
                inventario.getId(),
                inventario.getProductoId(),
                producto != null ? producto.name() : null,
                inventario.getUbicacionId(),
                ubicacion != null ? ubicacion.nombre() : null,
                inventario.getStockActual(),
                inventario.getStockMinimo(),
                inventario.getStockMaximo(),
                inventario.getFechaActualizacion()
        );
    }

    public Inventario toInventario(InventarioRequest request) {
        return Inventario.builder()
                .id(request.id())
                .productoId(request.productoId())
                .ubicacionId(request.ubicacionId())
                .stockActual(request.stockActual())
                .stockMinimo(request.stockMinimo())
                .stockMaximo(request.stockMaximo())
                .build();
    }
}