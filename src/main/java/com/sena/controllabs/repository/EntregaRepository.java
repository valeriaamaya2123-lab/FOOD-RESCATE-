package com.sena.controllabs.repository;

public interface EntregaRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntregaRepository extends JpaRepository<Entrega, Integer> {

    List<Entrega> findByPedido_IdPedido(Integer idPedido);

    List<Entrega> findByTipoEntrega(String tipoEntrega);

    List<Entrega> findByEstadoEntrega(String estadoEntrega);
}
}
