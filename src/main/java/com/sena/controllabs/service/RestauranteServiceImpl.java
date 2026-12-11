package com.sena.controllabs.service;

public class RestauranteServiceImpl {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Restaurante;
import com.sena.controllabs.repository.RestauranteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RestauranteServiceImpl implements RestauranteService {

    private final RestauranteRepository repository;

    public RestauranteServiceImpl(RestauranteRepository repository) {
        this.repository = repository;
    }

    public List<Restaurante> listar() {
        return repository.findAll();
    }

    public Optional<Restaurante> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Restaurante guardar(Restaurante restaurante) {
        return repository.save(restaurante);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}

}
