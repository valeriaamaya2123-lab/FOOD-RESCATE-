package com.sena.controllabs.service;

public interface PedidoService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Pedido;
import java.util.List;
import java.util.Optional;

public interface PedidoService {

    List<Pedido> listar();

    Optional<Pedido> buscarPorId(Integer id);

    List<Pedido> listarPorUsuario(Integer idUsuario);

    Pedido guardar(Pedido pedido);

    void eliminar(Integer id);
}

}
