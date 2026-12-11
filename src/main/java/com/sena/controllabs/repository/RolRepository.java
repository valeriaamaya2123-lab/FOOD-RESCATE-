package com.sena.controllabs.repository;

public class RolRepository {
    
package com.foodrescate.repository;

import com.foodrescate.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {

    Rol findByNombreRol(String nombreRol);

}

}
