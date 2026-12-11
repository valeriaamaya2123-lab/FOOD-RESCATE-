package com.sena.controllabs.service;

public class RolServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Rol;
import com.sena.controllabs.repository.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository repository;

    public RolServiceImpl(RolRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Rol> listar() {
        return repository.findAll();
    }

    @Override
    public Optional<Rol> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Rol guardar(Rol rol) {
        return repository.save(rol);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
