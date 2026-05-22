package com.tecsup.gestionpedidos.repository;

import com.tecsup.gestionpedidos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}