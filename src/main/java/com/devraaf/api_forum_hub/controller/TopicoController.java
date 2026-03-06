package com.devraaf.api_forum_hub.controller;

import com.devraaf.api_forum_hub.dto.DadosDetalhamentoTopico;
import com.devraaf.api_forum_hub.dto.DadosListagemTopicos;
import com.devraaf.api_forum_hub.dto.DadosTopico;
import com.devraaf.api_forum_hub.entity.topico.Topico;
import com.devraaf.api_forum_hub.repository.TopicoRepository;
import com.devraaf.api_forum_hub.service.TopicoService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @Autowired
    private TopicoRepository topicoRepository;

    private Topico topico;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DadosTopico dados, UriComponentsBuilder uriBuilder){
         topico = service.cadastrar(dados);

        var uri = uriBuilder
                .path("/topicos/{id}")
                .buildAndExpand(topico.getId())
                .toUri();
        return ResponseEntity.created(uri)
                .body(new DadosDetalhamentoTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTopicos>> listar(@PageableDefault(size = 10, sort = "dataDeCriacao", direction = Sort.Direction.DESC) Pageable paginacao){
        var page = topicoRepository.findAll(paginacao).map(DadosListagemTopicos::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id){
        topico = service.detalhar(id);
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity atualizar(@PathVariable Long id, @RequestBody @Valid DadosTopico dados, Authentication authentication){
        topico = service.atualizar(id, dados, authentication);
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity deletar(@PathVariable Long id, Authentication authentication){
        service.deletar(id, authentication);
        return ResponseEntity.noContent().build();
    }
}
