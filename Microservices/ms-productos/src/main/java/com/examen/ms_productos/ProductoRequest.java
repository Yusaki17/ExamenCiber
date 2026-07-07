package com.examen.ms_productos;

import jakarta.validation.constraints.NotNull;

public record ProductoRequest(
        Integer id,
        @NotNull(message = "Product name cannot be null")
        String nombre,
        String descripcion,
        @NotNull(message = "Price cannot be null")
        Double precio,
        Integer stock,
        String estado
) {}
