package com.pedido.pedidos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedido.pedidos.dtos.PedidoDTO;
import com.pedido.pedidos.entities.Pedido;
import com.pedido.pedidos.repositories.PedidoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping(value = "/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping(value = "/{id}")
    public PedidoDTO getPedido(@PathVariable Long id) {
        Pedido pedido = pedidoRepository.getReferenceById(id);
        PedidoDTO pedidoDTO = new PedidoDTO(pedido);
        return pedidoDTO;
    }
}
