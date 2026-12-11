package com.sena.controllabs.service;

public interface ComboSorpresaService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.ComboSorpresa;
import java.util.List;
import java.util.Optional;

public interface ComboSorpresaService {

    List<ComboSorpresa> listar();

    Optional<ComboSorpresa> buscarPorId(Integer id);

    List<ComboSorpresa> listarDisponibles();

    List<ComboSorpresa> listarPorCategoria(Integer idCategoria);

    ComboSorpresa guardar(ComboSorpresa combo);

    void eliminar(Integer id);
}

}
