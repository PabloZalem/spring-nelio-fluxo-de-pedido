package com.pedido.pedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedido.pedidos.entities.ItemDoPedido;
import com.pedido.pedidos.entities.ItemDoPedidoPK;

public interface ItemDoPedidoRepository extends JpaRepository<ItemDoPedido, ItemDoPedidoPK> {
    
}
