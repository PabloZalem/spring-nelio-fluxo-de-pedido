package com.pedido.pedidos.dtos;

import java.time.Instant;
import java.util.List;

import com.pedido.pedidos.entities.StatusDoPedido;

public class PedidoInsertDTO {
    private Instant momento;
    private StatusDoPedido status;
    private Long clienteId;
    private List<ItemInsertDTO> itens;

    // Getters e Setters
    public Instant getMomento() {
        return momento;
    }
    public void setMomento(Instant momento) {
        this.momento = momento;
    }
    public StatusDoPedido getStatus() {
        return status;
    }
    public void setStatus(StatusDoPedido status) {
        this.status = status;
    }
    public Long getClienteId() {
        return clienteId;
    }
    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
    public List<ItemInsertDTO> getItens() {
        return itens;
    }
    public void setItens(List<ItemInsertDTO> itens) {
        this.itens = itens;
    }
}
