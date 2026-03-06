package com.devraaf.api_forum_hub.entity.topico;

import com.devraaf.api_forum_hub.dto.DadosTopico;
import com.devraaf.api_forum_hub.entity.Curso;
import com.devraaf.api_forum_hub.entity.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Table(name = "topicos")
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensagem;
    private Date dataDeCriacao;

    @Column(name = "estado_topico")
    @Enumerated(EnumType.STRING)
    private Status estadoDoTopico = Status.NAO_RESPONDIDO;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;


    public Topico(DadosTopico dados, Curso curso, Usuario autor) {
        this.titulo = dados.titulo();
        this.mensagem = dados.mensagem();
        this.curso = curso;
        this.autor = autor;
        this.dataDeCriacao = new Date();
    }

    public void atualizarTopico(DadosTopico dados, Curso curso){
        this.titulo = dados.titulo();
        this.mensagem = dados.mensagem();
        this.curso = curso;
    }

}
