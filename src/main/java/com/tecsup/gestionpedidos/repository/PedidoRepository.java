package com.tecsup.gestionpedidos.repository;

import com.tecsup.gestionpedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
