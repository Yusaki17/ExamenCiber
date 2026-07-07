package com.examen.ms_inventario.Ubicacion;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "ms-productos", path = "/api/v1/productos")
public interface ProductClient {

    @GetMapping("/{id}")
    Optional<ProductResponse> getProductById(@PathVariable("id") Integer id);
}