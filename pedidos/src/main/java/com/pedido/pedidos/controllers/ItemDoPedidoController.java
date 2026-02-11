package com.pedido.pedidos.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedido.pedidos.dtos.ItemDoPedidoDTO;
import com.pedido.pedidos.dtos.ItemInsertDTO;
import com.pedido.pedidos.entities.ItemDoPedido;
import com.pedido.pedidos.entities.Pedido;
import com.pedido.pedidos.entities.Produto;
import com.pedido.pedidos.repositories.ItemDoPedidoRepository;
import com.pedido.pedidos.repositories.PedidoRepository;
import com.pedido.pedidos.repositories.ProdutoRepository;

@RestController
@RequestMapping("/itens")
public class ItemDoPedidoController {

    @Autowired
    private ItemDoPedidoRepository itemDoPedidoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // Criar itens de um pedido
    @PostMapping("/pedido/{pedidoId}")
    public ResponseEntity<Map<String, Object>> criarItens(@PathVariable Long pedidoId, @RequestBody List<ItemInsertDTO> itensDto) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        List<ItemDoPedido> itens = new ArrayList<>();

        for (ItemInsertDTO dto : itensDto) {
            Produto produto = produtoRepository.findById(dto.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemDoPedido item = new ItemDoPedido(pedido, produto, dto.getQuantidade(), produto.getPreco());
            itens.add(item);
        }

        List<ItemDoPedido> novosItens = itemDoPedidoRepository.saveAll(itens);

        List<ItemDoPedidoDTO> resposta = novosItens.stream()
                .map(ItemDoPedidoDTO::new)
                .toList();

        // Calcula o total 
        Double total = resposta.stream() 
            .mapToDouble(ItemDoPedidoDTO::getSubTotal) 
            .sum();

        // Monta a resposta com itens + total
        Map<String, Object> responseBody = new LinkedHashMap<>(); 
        responseBody.put("items", resposta); 
        responseBody.put("total", total);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    // Buscar itens de um pedido específico
    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<ItemDoPedidoDTO>> buscarItensPorPedido(@PathVariable Long pedidoId) {
        List<ItemDoPedido> itens = itemDoPedidoRepository.findByPedidoId(pedidoId);
        List<ItemDoPedidoDTO> resposta = itens.stream()
                .map(ItemDoPedidoDTO::new)
                .toList();
        return ResponseEntity.ok(resposta);
    }
}
