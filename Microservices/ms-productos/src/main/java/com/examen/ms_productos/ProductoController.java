package com.examen.ms_productos;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService service;

    @PostMapping()
    public ResponseEntity<Integer> createProducto(@Valid @RequestBody ProductoRequest producto) {
        return ResponseEntity.ok(service.createProducto(producto));
    }

    @GetMapping()
    public List<ProductoResponse> getProductos() {
        return service.getProductos();
    }

    @GetMapping("/estado/{estado}")
    public List<ProductoResponse> getProductosByEstado(@PathVariable String estado) {
        return service.getProductosByEstado(estado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> getProductoById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getProductoById(id));
    }

    @PutMapping()
    public ResponseEntity<Integer> updateProducto(@Valid @RequestBody ProductoRequest producto) {
        return ResponseEntity.ok(service.updateProducto(producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Integer id) {
        service.deleteProducto(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<Void> actualizarStock(@PathVariable Integer id, @RequestParam Integer cantidad) {
        service.actualizarStock(id, cantidad);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/stock/sumar")
    public ResponseEntity<Void> sumarStock(@PathVariable Integer id, @RequestParam Integer cantidad) {
        service.sumarStock(id, cantidad);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/stock/restar")
    public ResponseEntity<Void> restarStock(@PathVariable Integer id, @RequestParam Integer cantidad) {
        service.restarStock(id, cantidad);
        return ResponseEntity.ok().build();
    }
}
