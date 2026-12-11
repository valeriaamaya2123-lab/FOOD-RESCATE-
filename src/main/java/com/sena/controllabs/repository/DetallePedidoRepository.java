package com.sena.controllabs.repository;

public interface DetallePedidoRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {

    List<DetallePedido> findByPedido_IdPedido(Integer idPedido);

    List<DetallePedido> findByCombo_IdCombo(Integer idCombo);
}
}
