package com.sena.controllabs.repository;

public interface PedidoRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByUsuario_IdUsuario(Integer idUsuario);

    List<Pedido> findByEstado(String estado);
}
}
