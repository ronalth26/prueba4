package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // ️Productos con precio mayor a cierta cantidad
    List<Producto> findByPrecioGreaterThan(double precio);

    // Productos cuyo nombre comienza con cierta letra
    List<Producto> findByNombreStartingWithIgnoreCase(String letra);

    // Productos con precio entre un rango
    List<Producto> findByPrecioBetween(double precioMin, double precioMax);

    // Combinación: precio mayor que cierto valor y nombre que empieza con letraa
    List<Producto> findByPrecioGreaterThanAndNombreStartingWithIgnoreCase(double precio, String letra);


}
