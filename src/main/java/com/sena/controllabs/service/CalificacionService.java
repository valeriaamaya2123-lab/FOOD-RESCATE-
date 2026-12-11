package com.sena.controllabs.service;

public interface CalificacionService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Calificacion;
import java.util.List;
import java.util.Optional;

public interface CalificacionService {

    List<Calificacion> listar();

    Optional<Calificacion> buscarPorId(Integer id);

    List<Calificacion> listarPorUsuario(Integer idUsuario);

    List<Calificacion> listarPorCombo(Integer idCombo);

    Calificacion guardar(Calificacion calificacion);

    void eliminar(Integer id);
}

}
