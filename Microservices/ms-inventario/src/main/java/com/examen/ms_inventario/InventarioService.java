package com.examen.ms_inventario;

import com.examen.ms_inventario.Ubicacion.ProductClientService;
import com.examen.ms_inventario.Ubicacion.ProductResponse;
import com.examen.ms_inventario.Ubicacion.UbicacionClientService;
import com.examen.ms_inventario.Ubicacion.UbicacionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioRepository repository;
    private final InventarioMapper mapper;
    private final ProductClientService productClientService;
    private final UbicacionClientService ubicacionClientService;

    public List<InventarioResponse> getInventarios() {
        return repository.findAll().stream()
                .map(inventario -> {
                    ProductResponse producto = productClientService.getProductById(inventario.getProductoId()).orElse(null);
                    UbicacionResponse ubicacion = ubicacionClientService.getUbicacionById(inventario.getUbicacionId()).orElse(null);
                    return mapper.toInventarioResponse(inventario, producto, ubicacion);
                })
                .toList();
    }

    public InventarioResponse getInventarioById(Integer id) {
        if (id == null) {
            throw new InventarioException("Inventario ID cannot be null");
        }

        Inventario inventario = repository.findById(id)
                .orElseThrow(() -> new InventarioException("Inventario with ID %s not found".formatted(id)));

        ProductResponse producto = productClientService.getProductById(inventario.getProductoId()).orElse(null);
        UbicacionResponse ubicacion = ubicacionClientService.getUbicacionById(inventario.getUbicacionId()).orElse(null);

        return mapper.toInventarioResponse(inventario, producto, ubicacion);
    }

    public List<InventarioResponse> getInventariosByProductoId(Integer productoId) {
        if (productoId == null) {
            throw new InventarioException("Product ID cannot be null");
        }

        ProductResponse producto = productClientService.getProductById(productoId).orElse(null);

        return repository.findByProductoId(productoId).stream()
                .map(inventario -> {
                    UbicacionResponse ubicacion = ubicacionClientService.getUbicacionById(inventario.getUbicacionId()).orElse(null);
                    return mapper.toInventarioResponse(inventario, producto, ubicacion);
                })
                .toList();
    }

    public List<InventarioResponse> getInventariosByUbicacionId(Integer ubicacionId) {
        if (ubicacionId == null) {
            throw new InventarioException("Ubicacion ID cannot be null");
        }

        UbicacionResponse ubicacion = ubicacionClientService.getUbicacionById(ubicacionId).orElse(null);

        return repository.findByUbicacionId(ubicacionId).stream()
                .map(inventario -> {
                    ProductResponse producto = productClientService.getProductById(inventario.getProductoId()).orElse(null);
                    return mapper.toInventarioResponse(inventario, producto, ubicacion);
                })
                .toList();
    }

    public Integer createInventario(InventarioRequest request) {
        if (productClientService.getProductById(request.productoId()).isEmpty()) {
            throw new InventarioException("Product with ID %s not found".formatted(request.productoId()));
        }

        if (ubicacionClientService.getUbicacionById(request.ubicacionId()).isEmpty()) {
            throw new InventarioException("Ubicacion with ID %s not found".formatted(request.ubicacionId()));
        }

        if (repository.existsByProductoIdAndUbicacionId(request.productoId(), request.ubicacionId())) {
            throw new InventarioException("Inventario already exists for product %s in ubicacion %s"
                    .formatted(request.productoId(), request.ubicacionId()));
        }

        Inventario newInventario = mapper.toInventario(request);
        Inventario savedInventario = repository.save(newInventario);
        return savedInventario.getId();
    }

    public Integer updateInventario(InventarioRequest request) {
        if (request.id() == null) {
            throw new InventarioException("Inventario ID cannot be null");
        }

        Inventario existingInventario = repository.findById(request.id())
                .orElseThrow(() -> new InventarioException("Inventario with ID %s not found".formatted(request.id())));

        Inventario updatedInventario = mapper.toInventario(request);
        updatedInventario.setFechaActualizacion(new Date());

        repository.save(updatedInventario);
        return updatedInventario.getId();
    }

    public void deleteInventario(Integer id) {
        if (id == null) {
            throw new InventarioException("Inventario ID cannot be null");
        }
        if (!repository.existsById(id)) {
            throw new InventarioException("Inventario with ID %s not found".formatted(id));
        }
        repository.deleteById(id);
    }

    public void actualizarStock(Integer id, Integer cantidad) {
        Inventario inventario = repository.findById(id)
                .orElseThrow(() -> new InventarioException("Inventario with ID %s not found".formatted(id)));

        if (cantidad < 0) {
            throw new InventarioException("Stock quantity cannot be negative");
        }

        inventario.setStockActual(cantidad);
        inventario.setFechaActualizacion(new Date());
        repository.save(inventario);
    }

    public void sumarStock(Integer id, Integer cantidad) {
        Inventario inventario = repository.findById(id)
                .orElseThrow(() -> new InventarioException("Inventario with ID %s not found".formatted(id)));

        if (cantidad <= 0) {
            throw new InventarioException("Quantity must be positive");
        }

        inventario.setStockActual(inventario.getStockActual() + cantidad);
        inventario.setFechaActualizacion(new Date());
        repository.save(inventario);
    }

    public void restarStock(Integer id, Integer cantidad) {
        Inventario inventario = repository.findById(id)
                .orElseThrow(() -> new InventarioException("Inventario with ID %s not found".formatted(id)));

        if (cantidad <= 0) {
            throw new InventarioException("Quantity must be positive");
        }

        if (inventario.getStockActual() < cantidad) {
            throw new InventarioException("Insufficient stock. Current: %s, Requested: %s"
                    .formatted(inventario.getStockActual(), cantidad));
        }

        inventario.setStockActual(inventario.getStockActual() - cantidad);
        inventario.setFechaActualizacion(new Date());
        repository.save(inventario);
    }
}
