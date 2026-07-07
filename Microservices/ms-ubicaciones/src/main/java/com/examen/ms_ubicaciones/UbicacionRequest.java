package com.examen.ms_ubicaciones;

import jakarta.validation.constraints.NotNull;

public record UbicacionRequest(
        Integer id,
        @NotNull(message = "Ubicacion name cannot be null")
        String nombre,
        String descripcion
) {}
