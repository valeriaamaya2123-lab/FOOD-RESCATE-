package com.sena.controllabs.service;

public class PagoServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Pago;
import com.sena.controllabs.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoServiceImpl implements PagoService {

    private final PagoRepository repository;

    public PagoServiceImpl(PagoRepository repository) {
        this.repository = repository;
    }

    public List<Pago> listar() {
        return repository.findAll();
    }

    public Optional<Pago> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<Pago> listarPorPedido(Integer idPedido) {
        return repository.findByPedido_IdPedido(idPedido);
    }

    public Pago guardar(Pago pago) {
        return repository.save(pago);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
