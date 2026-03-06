package com.devraaf.api_forum_hub.dto;

import com.devraaf.api_forum_hub.entity.Usuario;

public record DadosAutor(String nome) {
    public DadosAutor(Usuario usuario){
        this(usuario.getNome());
    }
}
