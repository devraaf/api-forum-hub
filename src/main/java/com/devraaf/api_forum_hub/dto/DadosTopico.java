package com.devraaf.api_forum_hub.dto;


import jakarta.validation.constraints.NotBlank;

public record DadosTopico(
        @NotBlank(message = "Campo obrigatório")
        String titulo,
        @NotBlank (message = "Campo obrigatório")
        String nomeDoCurso,
        @NotBlank (message = "Campo obrigatório")
        String mensagem) {
}
