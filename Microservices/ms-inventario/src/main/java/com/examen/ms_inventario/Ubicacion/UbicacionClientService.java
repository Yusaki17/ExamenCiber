package com.examen.ms_inventario.Ubicacion;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UbicacionClientService {

    private final UbicacionClient ubicacionClient;

    public Optional<UbicacionResponse> getUbicacionById(Integer ubicacionId) {
        log.info("Consultando ubicación {} al servicio externo", ubicacionId);
        return ubicacionClient.getUbicacionById(ubicacionId);
    }
}