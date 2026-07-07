package com.examen.ms_inventario.Ubicacion;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        Integer price,
        String estado,
        Integer stock,
        Integer categoryId,
        String category
) {}
