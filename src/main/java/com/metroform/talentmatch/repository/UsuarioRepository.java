// repository/UsuarioRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}