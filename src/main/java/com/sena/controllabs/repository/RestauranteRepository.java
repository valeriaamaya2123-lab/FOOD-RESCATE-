package com.sena.controllabs.repository;

public interface RestauranteRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestauranteRepository extends JpaRepository<Restaurante, Integer> {

    Optional<Restaurante> findByNit(String nit);

    List<Restaurante> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByCorreo(String correo);
}
}
