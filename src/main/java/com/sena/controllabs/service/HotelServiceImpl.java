package com.sena.controllabs.service;

public class HotelServiceImpl {
   
package com.sena.controllabs.service;

import com.sena.controllabs.entity.Hotel;
import com.sena.controllabs.repository.HotelRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository repository;

    public HotelServiceImpl(HotelRepository repository) {
        this.repository = repository;
    }

    public List<Hotel> listar() {
        return repository.findAll();
    }

    public Optional<Hotel> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Hotel guardar(Hotel hotel) {
        return repository.save(hotel);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
 
}
