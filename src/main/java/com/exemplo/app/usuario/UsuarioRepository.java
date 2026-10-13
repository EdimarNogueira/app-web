package com.exemplo.app.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);   // SELECT ... WHERE email = ?

    boolean existsByEmail(String email);            // SELECT count(*) > 0 ... WHERE email = ?
}
