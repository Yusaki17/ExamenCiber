package com.examen.ms_inventario.Ubicacion;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductClientService {

    private final ProductClient productClient;

    public Optional<ProductResponse> getProductById(Integer productId) {
        log.info("Consultando producto {} al servicio externo", productId);
        return productClient.getProductById(productId);
    }
}
