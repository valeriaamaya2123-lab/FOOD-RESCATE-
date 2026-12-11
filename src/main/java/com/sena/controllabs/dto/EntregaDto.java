package com.sena.controllabs.dto;

public class EntregaDto {
    
package com.sena.controllabs.dto;

public record EntregaDTO(
    Integer idEntrega,
    Integer idPedido,
    String tipoEntrega,
    String estadoEntrega
) {}

}
