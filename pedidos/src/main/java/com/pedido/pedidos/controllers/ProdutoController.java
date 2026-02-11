package com.pedido.pedidos.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.pedido.pedidos.entities.Produto;
import com.pedido.pedidos.repositories.ProdutoRepository;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(value = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public List<Produto> getAllProdutos() {
        return produtoRepository.findAll();
    }

    @GetMapping(value = "/{id}")
    public Produto getProduto(@PathVariable Long id) {
        return produtoRepository.getReferenceById(id);
    }

    @PostMapping
    public Produto createProduto(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }

    @PutMapping(value = "/{id}")
    public Produto atualizarProduto(@PathVariable Long id, @RequestBody Produto produto) {
        Produto atualizarProduto = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        atualizarProduto.setNome(produto.getNome());
        atualizarProduto.setDescricao(produto.getDescricao());
        atualizarProduto.setPreco(produto.getPreco());
        atualizarProduto.setImgUrl(produto.getImgUrl());

        return produtoRepository.save(atualizarProduto);
    }

    @DeleteMapping(value = "/{id}")
    public void deleteProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
    }

}
