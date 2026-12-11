package com.sena.controllabs.service;

public class CalificacionServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Calificacion;
import com.sena.controllabs.repository.CalificacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CalificacionServiceImpl
        implements CalificacionService {

    private final CalificacionRepository repository;

    public CalificacionServiceImpl(
            CalificacionRepository repository) {
        this.repository = repository;
    }

    public List<Calificacion> listar() {
        return repository.findAll();
    }

    public Optional<Calificacion> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<Calificacion> listarPorUsuario(Integer idUsuario) {
        return repository.findByUsuario_IdUsuario(idUsuario);
    }

    public List<Calificacion> listarPorCombo(Integer idCombo) {
        return repository.findByCombo_IdCombo(idCombo);
    }

    public Calificacion guardar(Calificacion calificacion) {
        return repository.save(calificacion);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
