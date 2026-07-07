package com.examen.ms_ubicaciones;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UbicacionService {

    private final UbicacionRepository repository;
    private final UbicacionMapper mapper;

    public List<UbicacionResponse> getUbicaciones() {
        return repository.findAll().stream()
                .map(mapper::toUbicacionResponse)
                .toList();
    }

    public UbicacionResponse getUbicacionById(Integer id) {
        if (id == null) {
            throw new UbicacionException("Ubicacion ID cannot be null");
        }
        return repository.findById(id)
                .map(mapper::toUbicacionResponse)
                .orElse(null);
    }

    public Integer createUbicacion(UbicacionRequest request) {
        if (repository.existsByNombre(request.nombre())) {
            throw new UbicacionException("Ubicacion with name '%s' already exists".formatted(request.nombre()));
        }

        Ubicacion newUbicacion = mapper.toUbicacion(request);
        Ubicacion savedUbicacion = repository.save(newUbicacion);
        return savedUbicacion.getId();
    }

    public Integer updateUbicacion(UbicacionRequest request) {
        if (request.id() == null) {
            throw new UbicacionException("Ubicacion ID cannot be null");
        }

        Ubicacion existingUbicacion = repository.findById(request.id())
                .orElseThrow(() -> new UbicacionException("Ubicacion with ID %s not found".formatted(request.id())));

        if (!existingUbicacion.getNombre().equals(request.nombre()) &&
                repository.existsByNombre(request.nombre())) {
            throw new UbicacionException("Ubicacion with name '%s' already exists".formatted(request.nombre()));
        }

        Ubicacion updatedUbicacion = mapper.toUbicacion(request);
        repository.save(updatedUbicacion);
        return updatedUbicacion.getId();
    }

    public void deleteUbicacion(Integer id) {
        if (id == null) {
            throw new UbicacionException("Ubicacion ID cannot be null");
        }
        if (!repository.existsById(id)) {
            throw new UbicacionException("Ubicacion with ID %s not found".formatted(id));
        }
        repository.deleteById(id);
    }
}
