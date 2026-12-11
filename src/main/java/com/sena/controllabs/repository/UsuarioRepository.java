package com.sena.controllabs.repository;

public interface UsuarioRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByCorreo(String correo);

    boolean existsByCorreo(String correo);

    List<Usuario> findByRol_IdRol(Integer idRol);
}
}
