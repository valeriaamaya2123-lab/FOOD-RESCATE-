package com.sena.controllabs.service;

public interface DetallePedidoService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.DetallePedido;
import java.util.List;
import java.util.Optional;

public interface DetallePedidoService {

    List<DetallePedido> listar();

    Optional<DetallePedido> buscarPorId(Integer id);

    List<DetallePedido> listarPorPedido(Integer idPedido);

    DetallePedido guardar(DetallePedido detalle);

    void eliminar(Integer id);
}

}
