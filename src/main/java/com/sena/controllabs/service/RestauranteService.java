package com.sena.controllabs.service;

public interface RestauranteService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Restaurante;
import java.util.List;
import java.util.Optional;

public interface RestauranteService {

    List<Restaurante> listar();

    Optional<Restaurante> buscarPorId(Integer id);

    Restaurante guardar(Restaurante restaurante);

    void eliminar(Integer id);
}

}
