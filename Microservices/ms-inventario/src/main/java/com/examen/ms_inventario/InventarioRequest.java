package com.examen.ms_inventario;

import jakarta.validation.constraints.NotNull;

public record InventarioRequest(
        Integer id,
        @NotNull(message = "Product ID cannot be null")
        Integer productoId,
        @NotNull(message = "Ubicacion ID cannot be null")
        Integer ubicacionId,
        Integer stockActual,
        Integer stockMinimo,
        Integer stockMaximo
) {}