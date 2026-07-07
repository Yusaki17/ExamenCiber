package com.examen.ms_productos;

import java.util.Date;

public record ProductoResponse(
        Integer id,
        String nombre,
        String descripcion,
        Double precio,
        Integer stock,
        String estado,
        Date fechaCreacion
) {}
