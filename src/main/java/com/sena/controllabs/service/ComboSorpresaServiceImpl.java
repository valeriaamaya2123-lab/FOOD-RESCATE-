package com.sena.controllabs.service;

public class ComboSorpresaServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.ComboSorpresa;
import com.sena.controllabs.repository.ComboSorpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComboSorpresaServiceImpl
        implements ComboSorpresaService {

    private final ComboSorpresaRepository repository;

    public ComboSorpresaServiceImpl(
            ComboSorpresaRepository repository) {
        this.repository = repository;
    }

    public List<ComboSorpresa> listar() {
        return repository.findAll();
    }

    public Optional<ComboSorpresa> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public List<ComboSorpresa> listarDisponibles() {
        return repository.findByCantidadDisponibleGreaterThan(0);
    }

    public List<ComboSorpresa> listarPorCategoria(Integer idCategoria) {
        return repository.findByCategoria_IdCategoria(idCategoria);
    }

    public ComboSorpresa guardar(ComboSorpresa combo) {
        return repository.save(combo);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
