package com.sena.controllabs.service;

public interface PagoService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Pago;
import java.util.List;
import java.util.Optional;

public interface PagoService {

    List<Pago> listar();

    Optional<Pago> buscarPorId(Integer id);

    List<Pago> listarPorPedido(Integer idPedido);

    Pago guardar(Pago pago);

    void eliminar(Integer id);
}

}
