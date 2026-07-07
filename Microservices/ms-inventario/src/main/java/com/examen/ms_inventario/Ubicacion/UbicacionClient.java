package com.examen.ms_inventario.Ubicacion;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "ms-ubicaciones", path = "/api/v1/ubicaciones")
public interface UbicacionClient {

    @GetMapping("/{id}")
    Optional<UbicacionResponse> getUbicacionById(@PathVariable("id") Integer id);
}