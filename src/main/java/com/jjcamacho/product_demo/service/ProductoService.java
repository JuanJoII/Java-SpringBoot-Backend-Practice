package com.jjcamacho.product_demo.service;

import com.jjcamacho.product_demo.entity.Producto;
import com.jjcamacho.product_demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public Optional<Producto> findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        return productoRepository.findById(id);
    }

    public Producto save(Producto producto) {
        validateProducto(producto);
        return productoRepository.save(producto);
    }

    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        if (!productoRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe un producto con el ID: " + id);
        }
        productoRepository.deleteById(id);
    }

    private void validateProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es requerido");
        }
        if (producto.getPrecio() == null) {
            throw new IllegalArgumentException("El precio del producto es requerido");
        }
        if (producto.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo");
        }
    }
}