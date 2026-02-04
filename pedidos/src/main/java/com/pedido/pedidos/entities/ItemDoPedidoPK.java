package com.pedido.pedidos.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class ItemDoPedidoPK implements Serializable {

    private Long pedidoId;
    private Long produtoId;

    // getters e setters

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ItemDoPedidoPK))
            return false;
        ItemDoPedidoPK that = (ItemDoPedidoPK) o;
        return Objects.equals(pedidoId, that.pedidoId) &&
                Objects.equals(produtoId, that.produtoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pedidoId, produtoId);
    }
}
