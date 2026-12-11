package com.sena.controllabs.dto;

public class PedidoDto {
    
package com.sena.controllabs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoDTO(
    Integer idPedido,
    Integer idUsuario,
    String nombreUsuario,
    LocalDateTime fechaPedido,
    BigDecimal total,
    String estado
) {}

}
