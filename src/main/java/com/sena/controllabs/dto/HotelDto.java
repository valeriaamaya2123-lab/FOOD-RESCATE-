package com.sena.controllabs.dto;

public class HotelDto {
    
package com.sena.controllabs.dto;

public record HotelDTO(
    Integer idHotel,
    String nombre,
    String nit,
    String direccion,
    String telefono,
    String correo
) {}

}
