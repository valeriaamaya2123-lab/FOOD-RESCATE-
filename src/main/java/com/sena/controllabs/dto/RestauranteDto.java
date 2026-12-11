package com.sena.controllabs.dto;

public class RestauranteDto {
    
package com.sena.controllabs.dto;

public record RestauranteDTO(
    Integer idRestaurante,
    String nombre,
    String nit,
    String direccion,
    String telefono,
    String correo
) {}

}
