package com.devraaf.api_forum_hub.dto;

import com.devraaf.api_forum_hub.entity.Curso;
import com.devraaf.api_forum_hub.entity.Usuario;
import com.devraaf.api_forum_hub.entity.topico.Status;
import com.devraaf.api_forum_hub.entity.topico.Topico;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public record DadosDetalhamentoTopico(
        Long id,
        String titulo,
        String mensagem,
        @JsonFormat(pattern = "dd/MM/yyyy")
        Date dataDeCriacao,
        DadosAutor autor,
        DadosCurso curso,
        Status estadoDoTopico
) {
    public DadosDetalhamentoTopico(Topico topico){
        this(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getDataDeCriacao(), new DadosAutor(topico.getAutor()), new DadosCurso(topico.getCurso()), topico.getEstadoDoTopico());
    }
}
