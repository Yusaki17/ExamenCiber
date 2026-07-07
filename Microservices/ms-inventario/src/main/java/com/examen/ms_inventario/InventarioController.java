package com.examen.ms_inventario;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioService service;

    @PostMapping()
    public ResponseEntity<Integer> createInventario(@Valid @RequestBody InventarioRequest inventario) {
        return ResponseEntity.ok(service.createInventario(inventario));
    }

    @GetMapping()
    public List<InventarioResponse> getInventarios() {
        return service.getInventarios();
    }

    @GetMapping("/producto/{productoId}")
    public List<InventarioResponse> getInventariosByProductoId(@PathVariable Integer productoId) {
        return service.getInventariosByProductoId(productoId);
    }

    @GetMapping("/ubicacion/{ubicacionId}")
    public List<InventarioResponse> getInventariosByUbicacionId(@PathVariable Integer ubicacionId) {
        return service.getInventariosByUbicacionId(ubicacionId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventarioResponse> getInventarioById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getInventarioById(id));
    }

    @PutMapping()
    public ResponseEntity<Integer> updateInventario(@Valid @RequestBody InventarioRequest inventario) {
        return ResponseEntity.ok(service.updateInventario(inventario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventario(@PathVariable Integer id) {
        service.deleteInventario(id);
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
