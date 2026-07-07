package com.examen.ms_productos;

import org.springframework.stereotype.Service;

@Service
public class ProductoMapper {

    public ProductoResponse toProductoResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getEstado(),
                producto.getFechaCreacion()
        );
    }

    public Producto toProducto(ProductoRequest request) {
        return Producto.builder()
                .id(request.id())
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .precio(request.precio())
                .stock(request.stock())
                .estado(request.estado())
                .build();
    }
}
