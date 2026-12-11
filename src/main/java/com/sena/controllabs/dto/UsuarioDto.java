package com.sena.controllabs.dto;

public class UsuarioDto {
    
package com.sena.controllabs.dto;

import java.time.LocalDateTime;

public record UsuarioDTO(
    Integer idUsuario,
    String nombre,
    String apellido,
    String correo,
    String telefono,
    LocalDateTime fechaRegistro,
    Integer idRol,
    String nombreRol
) {}

}
