package com.sena.controllabs.service;

public interface EntregaService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Entrega;
import java.util.List;
import java.util.Optional;

public interface EntregaService {

    List<Entrega> listar();

    Optional<Entrega> buscarPorId(Integer id);

    List<Entrega> listarPorPedido(Integer idPedido);

    Entrega guardar(Entrega entrega);

    void eliminar(Integer id);
}

}
