package com.examen.ms_productos;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;

    public List<ProductoResponse> getProductos() {
        return repository.findAll().stream()
                .map(mapper::toProductoResponse)
                .toList();
    }

    public ProductoResponse getProductoById(Integer id) {
        if (id == null) {
            throw new ProductoException("Producto ID cannot be null");
        }
        return repository.findById(id)
                .map(mapper::toProductoResponse)
                .orElse(null);
    }

    public List<ProductoResponse> getProductosByEstado(String estado) {
        if (estado == null) {
            throw new ProductoException("Estado cannot be null");
        }
        return repository.findByEstado(estado).stream()
                .map(mapper::toProductoResponse)
                .toList();
    }

    public Integer createProducto(ProductoRequest request) {
        if (repository.existsByNombre(request.nombre())) {
            throw new ProductoException("Producto with name '%s' already exists".formatted(request.nombre()));
        }

        Producto newProducto = mapper.toProducto(request);
        Producto savedProducto = repository.save(newProducto);
        return savedProducto.getId();
    }

    public Integer updateProducto(ProductoRequest request) {
        if (request.id() == null) {
            throw new ProductoException("Producto ID cannot be null");
        }

        Producto existingProducto = repository.findById(request.id())
                .orElseThrow(() -> new ProductoException("Producto with ID %s not found".formatted(request.id())));

        if (!existingProducto.getNombre().equals(request.nombre()) &&
                repository.existsByNombre(request.nombre())) {
            throw new ProductoException("Producto with name '%s' already exists".formatted(request.nombre()));
        }

        Producto updatedProducto = mapper.toProducto(request);
        repository.save(updatedProducto);
        return updatedProducto.getId();
    }

    public void deleteProducto(Integer id) {
        if (id == null) {
            throw new ProductoException("Producto ID cannot be null");
        }
        if (!repository.existsById(id)) {
            throw new ProductoException("Producto with ID %s not found".formatted(id));
        }
        repository.deleteById(id);
    }

    public void actualizarStock(Integer id, Integer cantidad) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoException("Producto with ID %s not found".formatted(id)));

        if (cantidad < 0) {
            throw new ProductoException("Stock quantity cannot be negative");
        }

        producto.setStock(cantidad);
        repository.save(producto);
    }

    public void sumarStock(Integer id, Integer cantidad) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoException("Producto with ID %s not found".formatted(id)));

        if (cantidad <= 0) {
            throw new ProductoException("Quantity must be positive");
        }

        producto.setStock(producto.getStock() + cantidad);
        repository.save(producto);
    }

    public void restarStock(Integer id, Integer cantidad) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductoException("Producto with ID %s not found".formatted(id)));

        if (cantidad <= 0) {
            throw new ProductoException("Quantity must be positive");
        }

        if (producto.getStock() < cantidad) {
            throw new ProductoException("Insufficient stock. Current: %s, Requested: %s"
                    .formatted(producto.getStock(), cantidad));
        }

        producto.setStock(producto.getStock() - cantidad);
        repository.save(producto);
    }
}
