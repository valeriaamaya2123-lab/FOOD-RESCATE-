package com.sena.controllabs.service;

public interface CategoriaService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    List<Categoria> listar();

    Optional<Categoria> buscarPorId(Integer id);

    Categoria guardar(Categoria categoria);

    void eliminar(Integer id);
}

}
