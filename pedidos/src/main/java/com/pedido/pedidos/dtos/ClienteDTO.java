package com.pedido.pedidos.dtos;

import com.pedido.pedidos.entities.Usuario;

public class ClienteDTO {
    private Long id;
    private String nome;

    // Construtores
    public ClienteDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
    }

    public ClienteDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    // toString
    @Override
    public String toString() {
        return "ClienteDTO [id=" + id + ", nome=" + nome + "]";
    }
}
