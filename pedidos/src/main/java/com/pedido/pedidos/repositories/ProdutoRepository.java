package com.pedido.pedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedido.pedidos.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
}
