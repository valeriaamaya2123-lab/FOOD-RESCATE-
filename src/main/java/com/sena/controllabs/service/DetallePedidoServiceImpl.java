package com.sena.controllabs.service;

public class DetallePedidoServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.DetallePedido;
import com.sena.controllabs.repository.DetallePedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetallePedidoServiceImpl
        implements DetallePedidoService {

    private final DetallePedidoRepository repository;

    public DetallePedidoServiceImpl(
            DetallePedidoRepository repository) {
        this.repository = repository;
    }

    public List<DetallePedido> listar() {
        return repository.findAll();
    }

    public Optional<DetallePedido> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<DetallePedido> listarPorPedido(Integer idPedido) {
        return repository.findByPedido_IdPedido(idPedido);
    }

    public DetallePedido guardar(DetallePedido detalle) {
        return repository.save(detalle);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
