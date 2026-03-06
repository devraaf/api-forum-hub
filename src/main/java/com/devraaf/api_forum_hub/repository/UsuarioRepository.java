package com.devraaf.api_forum_hub.repository;

import com.devraaf.api_forum_hub.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    UserDetails findByEmail(String email);

    Optional<Usuario> findUsuarioByEmail(String email);
}
