package com.sena.controllabs.service;

public class PedidoServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Pedido;
import com.sena.controllabs.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository repository;

    public PedidoServiceImpl(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listar() {
        return repository.findAll();
    }

    public Optional<Pedido> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<Pedido> listarPorUsuario(Integer idUsuario) {
        return repository.findByUsuario_IdUsuario(idUsuario);
    }

    public Pedido guardar(Pedido pedido) {
        return repository.save(pedido);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
