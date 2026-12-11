package com.sena.controllabs.dto;

public class PagoDto {
    
package com.sena.controllabs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagoDTO(
    Integer idPago,
    Integer idPedido,
    String metodoPago,
    BigDecimal valor,
    LocalDateTime fechaPago,
    String estadoPago
) {}

}
