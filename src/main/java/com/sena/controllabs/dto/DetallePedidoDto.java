package com.sena.controllabs.dto;

public class DetallePedidoDto {
    
package com.sena.controllabs.dto;

import java.math.BigDecimal;

public record DetallePedidoDTO(
    Integer idDetalle,
    Integer idPedido,
    Integer idCombo,
    String nombreCombo,
    Integer cantidad,
    BigDecimal subtotal
) {}

}
