package com.sena.controllabs.repository;

public interface ComboSorpresaRepository {
    
package com.sena.controllabs.repository;

import com.sena.controllabs.entity.ComboSorpresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ComboSorpresaRepository extends JpaRepository<ComboSorpresa, Integer> {

    List<ComboSorpresa> findByPrecio(BigDecimal precio);

    List<ComboSorpresa> findByCantidadDisponibleGreaterThan(Integer cantidad);

    List<ComboSorpresa> findByCategoria_IdCategoria(Integer idCategoria);

    List<ComboSorpresa> findByRestaurante_IdRestaurante(Integer idRestaurante);

    List<ComboSorpresa> findByNombreCombo(String nombreCombo);
}
}
