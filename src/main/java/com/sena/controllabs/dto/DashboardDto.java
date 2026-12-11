package com.sena.controllabs.dto;

public class DashboardDto {
    
package com.sena.controllabs.dto;

import java.math.BigDecimal;

public record DashboardDTO(
    Long totalUsuarios,
    Long totalRestaurantes,
    Long totalHoteles,
    Long totalCombos,
    Long totalPedidos,
    BigDecimal ventasTotales
) {}

}
