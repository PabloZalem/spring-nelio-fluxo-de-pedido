package com.pedido.pedidos.dtos;

import com.pedido.pedidos.entities.ItemDoPedido;

public class ItemDoPedidoDTO {
    private Long produtoId;
    private String nome;
    private Double preco;
    private Integer quantidade;
    private String imgURL;
    private Double subTotal;

    // Construtores
    public ItemDoPedidoDTO(ItemDoPedido item) {
        this.produtoId = item.getProduto().getId();
        this.nome = item.getProduto().getNome();
        this.preco = item.getProduto().getPreco();
        this.quantidade = item.getQuantidade();
        this.imgURL = item.getProduto().getImgUrl();
        this.subTotal = item.getSubTotal();
    }

    public ItemDoPedidoDTO(Long produtoId, String nome, Double preco, Integer quantidade, String imgURL,
            Double subTotal) {
        this.produtoId = produtoId;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.imgURL = imgURL;
        this.subTotal = subTotal;
    }

    // Getters e Setters
    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getImgURL() {
        return imgURL;
    }

    public void setImgURL(String imgURL) {
        this.imgURL = imgURL;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }

    // toString
    @Override
    public String toString() {
        return "ItemDoPedidoDTO [produtoId=" + produtoId + ", nome=" + nome + ", preco=" + preco + ", quantidade="
                + quantidade + ", imgURL=" + imgURL + ", subTotal=" + subTotal + "]";
    }
}
