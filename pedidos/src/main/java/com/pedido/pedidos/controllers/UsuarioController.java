package com.pedido.pedidos.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedido.pedidos.dtos.ClienteDTO;
import com.pedido.pedidos.entities.Produto;
import com.pedido.pedidos.entities.Usuario;
import com.pedido.pedidos.repositories.UsuarioRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = "/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping(value = "/{id}")
    public ClienteDTO getUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioRepository.getReferenceById(id);
        return new ClienteDTO(usuario);
    }

    @GetMapping
    public List<Usuario> getAllProdutos() {
        return usuarioRepository.findAll();
    }

    @PostMapping
    public ClienteDTO createUsuario(@RequestBody Usuario usuario) {
        Usuario savedUsuario = usuarioRepository.save(usuario);
        return new ClienteDTO(savedUsuario);
    }

    @PutMapping(value = "/{id}")
    public ClienteDTO updateUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario existingUsuario = usuarioRepository.findById(id).orElseThrow();
        existingUsuario.setNome(usuario.getNome());
        existingUsuario.setEmail(usuario.getEmail());
        existingUsuario.setSenha(usuario.getSenha());
        Usuario updatedUsuario = usuarioRepository.save(existingUsuario);
        return new ClienteDTO(updatedUsuario);
    }

    @DeleteMapping(value = "/{id}")
    public void deleteUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }
}
