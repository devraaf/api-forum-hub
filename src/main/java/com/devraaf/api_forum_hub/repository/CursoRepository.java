package com.devraaf.api_forum_hub.repository;

import com.devraaf.api_forum_hub.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    Optional<Curso> findFirstByNomeContainingIgnoreCase(String nome);

}
