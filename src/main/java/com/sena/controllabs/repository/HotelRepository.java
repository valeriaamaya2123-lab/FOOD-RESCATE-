package com.sena.controllabs.repository;

public interface HotelRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

    Optional<Hotel> findByNit(String nit);

    List<Hotel> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByCorreo(String correo);
}
}
