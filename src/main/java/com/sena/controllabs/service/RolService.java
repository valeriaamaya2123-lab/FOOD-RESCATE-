package com.sena.controllabs.service;

public interface RolService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {

    List<Rol> listar();

    Optional<Rol> buscarPorId(Integer id);

    Rol guardar(Rol rol);

    void eliminar(Integer id);
}

}
