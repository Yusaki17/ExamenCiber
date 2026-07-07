package com.examen.ms_ubicaciones;

import org.springframework.stereotype.Service;

@Service
public class UbicacionMapper {

    public UbicacionResponse toUbicacionResponse(Ubicacion ubicacion) {
        return new UbicacionResponse(
                ubicacion.getId(),
                ubicacion.getNombre(),
                ubicacion.getDescripcion()
        );
    }

    public Ubicacion toUbicacion(UbicacionRequest request) {
        return Ubicacion.builder()
                .id(request.id())
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .build();
    }
}
