package com.pedido.pedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedido.pedidos.entities.Usuario;

public interface ClienteRepository extends JpaRepository<Usuario, Long> {
    
}
