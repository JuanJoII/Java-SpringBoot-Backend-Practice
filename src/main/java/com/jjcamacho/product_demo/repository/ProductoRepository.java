package com.jjcamacho.product_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jjcamacho.product_demo.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
