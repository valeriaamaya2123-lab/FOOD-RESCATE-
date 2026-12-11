package com.sena.controllabs.dto;

public class CalificacionDto {
    
package com.sena.controllabs.dto;

public record CalificacionDTO(
    Integer idCalificacion,
    Integer idUsuario,
    Integer idCombo,
    Integer puntuacion,
    String comentario
) {}

}
