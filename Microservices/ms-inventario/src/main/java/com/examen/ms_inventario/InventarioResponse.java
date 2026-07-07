package com.examen.ms_inventario;

import java.util.Date;

public record InventarioResponse(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer ubicacionId,
        String ubicacionNombre,
        Integer stockActual,
        Integer stockMinimo,
        Integer stockMaximo,
        Date fechaActualizacion
) {}
