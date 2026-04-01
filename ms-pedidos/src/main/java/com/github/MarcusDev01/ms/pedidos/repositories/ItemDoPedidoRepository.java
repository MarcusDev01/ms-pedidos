package com.github.MarcusDev01.ms.pedidos.repositories;

import com.github.MarcusDev01.ms.pedidos.entities.ItemDoPedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemDoPedidoRepository extends JpaRepository<ItemDoPedido, Long> {
}
