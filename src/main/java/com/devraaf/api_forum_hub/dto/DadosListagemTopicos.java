package com.devraaf.api_forum_hub.dto;

import com.devraaf.api_forum_hub.entity.topico.Topico;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public record DadosListagemTopicos(
        Long id,
        String titulo,
        String mensagem,
        @JsonFormat(pattern = "dd/MM/yyyy")
        Date dataDeCriacao) {

    public DadosListagemTopicos(Topico topico){
        this(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getDataDeCriacao());
    }
}
