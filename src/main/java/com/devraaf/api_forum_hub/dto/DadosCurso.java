package com.devraaf.api_forum_hub.dto;

import com.devraaf.api_forum_hub.entity.Curso;

public record DadosCurso(String nomeDoCurso, String categoria) {
    public DadosCurso(Curso curso){
        this(curso.getNome(), curso.getCategoria());
    }
}
