package com.sena.controllabs.repository;

public interface PagoRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    List<Pago> findByPedido_IdPedido(Integer idPedido);

    List<Pago> findByMetodoPago(String metodoPago);

    List<Pago> findByEstadoPago(String estadoPago);
}
}
