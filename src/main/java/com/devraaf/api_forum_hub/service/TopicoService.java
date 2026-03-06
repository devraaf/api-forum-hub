package com.devraaf.api_forum_hub.service;

import com.devraaf.api_forum_hub.dto.DadosTopico;
import com.devraaf.api_forum_hub.entity.Curso;
import com.devraaf.api_forum_hub.entity.Usuario;
import com.devraaf.api_forum_hub.entity.topico.Topico;
import com.devraaf.api_forum_hub.infra.exceptions.BuscaException;
import com.devraaf.api_forum_hub.infra.exceptions.ValidacaoException;
import com.devraaf.api_forum_hub.repository.CursoRepository;
import com.devraaf.api_forum_hub.repository.TopicoRepository;
import com.devraaf.api_forum_hub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

//Atributos de repositorios
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

//Métodos do controller
    @Transactional
    public Topico cadastrar(DadosTopico dados){
        verificaDuplicidade(dados, null);
        Curso curso = buscarCurso(dados.nomeDoCurso());
        Usuario autor = buscarUsuario();
        Topico topico = new Topico(dados, curso, autor);
        return topicoRepository.save(topico);
    }

    @Transactional
    public Topico atualizar(Long id, DadosTopico dados, Authentication authentication){
        Topico topico = buscarTopico(id);
        verificaDuplicidade(dados, id);
        Usuario usuarioLogado = (Usuario) authentication.getPrincipal();
        if (!topico.getAutor().getId().equals(usuarioLogado.getId())) {
            throw new ValidacaoException("Você não tem permissão para atualizar este tópico");
        }
        Curso curso = buscarCurso(dados.nomeDoCurso());
        topico.atualizarTopico(dados, curso);
        return topico;
    }

    public Topico detalhar(Long id){
        buscarTopico(id);
        return topicoRepository.getReferenceById(id);
    }

    @Transactional
    public void deletar(Long id, Authentication authentication) {
       Topico topico = buscarTopico(id);
        Usuario usuarioLogado = (Usuario) authentication.getPrincipal();
        if (!topico.getAutor().getId().equals(usuarioLogado.getId())) {
            throw new ValidacaoException("Você não tem permissão para excluir este tópico");
        }
        topicoRepository.deleteById(id);
    }


//Métodos de verificação
    private Topico buscarTopico(Long id) {
        return topicoRepository.findById(id)
                .orElseThrow(() -> new BuscaException(HttpStatus.NOT_FOUND,"Tópico não encontrado"));
    }

    private void verificaDuplicidade(DadosTopico dados, Long id){
        boolean existe;
        if (id == null) {
            existe = topicoRepository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem());
        } else {
            existe = topicoRepository.existsByTituloAndMensagemAndIdNot(dados.titulo(), dados.mensagem(), id);
        }
        if (existe) {
            throw new BuscaException(HttpStatus.BAD_REQUEST, "Já existe um tópico com o mesmo título e mensagem");
        }
    }

    private Curso buscarCurso(String nomeDoCurso) {
        return cursoRepository
                .findFirstByNomeContainingIgnoreCase(nomeDoCurso)
                .orElseThrow(() -> new BuscaException(HttpStatus.NOT_FOUND, "Curso não encontrado"));
    }

    private Usuario buscarUsuario(){
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();
        Usuario autor = usuarioRepository.findUsuarioByEmail(email)
                .orElseThrow(() -> new BuscaException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
        return autor;
    }
}
