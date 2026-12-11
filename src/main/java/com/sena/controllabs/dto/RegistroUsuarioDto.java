package com.sena.controllabs.dto;

public class RegistroUsuarioDto {
    
package com.sena.controllabs.dto;

public record RegistroUsuarioDTO(
    String nombre,
    String apellido,
    String correo,
    String contrasena,
    String telefono,
    Integer idRol
) {}

}
