package com.pedido.pedidos.dtos;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.pedido.pedidos.entities.ItemDoPedido;
import com.pedido.pedidos.entities.Pedido;
import com.pedido.pedidos.entities.StatusDoPedido;

public class PedidoDTO {
    private Long id;
    private Instant momento;
    private StatusDoPedido status;
    private ClienteDTO cliente;
    private List<ItemDoPedidoDTO> itens = new ArrayList<>();
    private Double total;

    // Construtores
    public PedidoDTO(Pedido pedido) {
        this.id = pedido.getId();
        this.momento = pedido.getMomento();
        this.status = pedido.getStatus();
        this.cliente = new ClienteDTO(pedido.getCliente());

        for (ItemDoPedido item : pedido.getItens()) {
            ItemDoPedidoDTO itemDTO = new ItemDoPedidoDTO(item);
            this.itens.add(itemDTO);
        }

        this.total = calcularTotal();
    }

    public PedidoDTO(Long id, Instant momento, StatusDoPedido status, ClienteDTO cliente) {
        this.id = id;
        this.momento = momento;
        this.status = status;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.total = calcularTotal();
    }

    private Double calcularTotal() {
        return itens.stream()
                .mapToDouble(ItemDoPedidoDTO::getSubTotal)
                .sum();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public List<ItemDoPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemDoPedidoDTO> itens) {
        this.itens = itens;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    // toString
    @Override
    public String toString() {
        return "PedidoDTO [id=" + id + ", momento=" + momento + ", status=" + status + ", cliente=" + cliente
                + ", itens=" + itens + ", total=" + total + "]";
    }
}
