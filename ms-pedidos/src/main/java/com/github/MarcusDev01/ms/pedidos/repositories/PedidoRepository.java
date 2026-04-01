package com.github.MarcusDev01.ms.pedidos.repositories;

import com.github.MarcusDev01.ms.pedidos.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
