package com.examen.ms_ubicaciones;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ubicaciones")
@RequiredArgsConstructor
public class UbicacionController {

    private final UbicacionService service;

    @PostMapping()
    public ResponseEntity<Integer> createUbicacion(@Valid @RequestBody UbicacionRequest ubicacion) {
        return ResponseEntity.ok(service.createUbicacion(ubicacion));
    }

    @GetMapping()
    public List<UbicacionResponse> getUbicaciones() {
        return service.getUbicaciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UbicacionResponse> getUbicacionById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getUbicacionById(id));
    }

    @PutMapping()
    public ResponseEntity<Integer> updateUbicacion(@Valid @RequestBody UbicacionRequest ubicacion) {
        return ResponseEntity.ok(service.updateUbicacion(ubicacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUbicacion(@PathVariable Integer id) {
        service.deleteUbicacion(id);
        return ResponseEntity.ok().build();
    }
}
