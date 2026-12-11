package com.sena.controllabs.service;

public class EntregaServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Entrega;
import com.sena.controllabs.repository.EntregaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntregaServiceImpl implements EntregaService {

    private final EntregaRepository repository;

    public EntregaServiceImpl(EntregaRepository repository) {
        this.repository = repository;
    }

    public List<Entrega> listar() {
        return repository.findAll();
    }

    public Optional<Entrega> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<Entrega> listarPorPedido(Integer idPedido) {
        return repository.findByPedido_IdPedido(idPedido);
    }

    public Entrega guardar(Entrega entrega) {
        return repository.save(entrega);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
