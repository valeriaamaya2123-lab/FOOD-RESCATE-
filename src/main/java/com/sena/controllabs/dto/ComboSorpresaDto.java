package com.sena.controllabs.dto;

public class ComboSorpresaDto {
    
package com.sena.controllabs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ComboSorpresaDTO(
    Integer idCombo,
    String nombreCombo,
    String descripcion,
    BigDecimal precio,
    Integer cantidadDisponible,
    LocalDateTime fechaPublicacion,
    Integer idCategoria,
    String nombreCategoria,
    Integer idRestaurante,
    String nombreRestaurante
) {}

}
