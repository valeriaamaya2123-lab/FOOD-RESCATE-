package com.sena.controllabs.service;

public interface HotelService {
    
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Hotel;
import java.util.List;
import java.util.Optional;

public interface HotelService {

    List<Hotel> listar();

    Optional<Hotel> buscarPorId(Integer id);

    Hotel guardar(Hotel hotel);

    void eliminar(Integer id);
}

}
