package com.sena.controllabs.repository;

public interface CalificacionRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CalificacionRepository extends JpaRepository<Calificacion, Integer> {

    List<Calificacion> findByUsuario_IdUsuario(Integer idUsuario);

    List<Calificacion> findByCombo_IdCombo(Integer idCombo);

    List<Calificacion> findByPuntuacion(Integer puntuacion);
}
}
