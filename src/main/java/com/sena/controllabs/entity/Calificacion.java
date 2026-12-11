package com.sena.controllabs.entity;

public class Calificacion {
    
package com.sena.controllabs.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "calificaciones", schema = "food_rescate")
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_calificacion")
    private Integer idCalificacion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_combo")
    private ComboSorpresa combo;

    @Column(name = "puntuacion")
    private Integer puntuacion;

    @Column(name = "comentario")
    private String comentario;

    public Calificacion() {}

    public Integer getIdCalificacion() {
        return idCalificacion;
    }

    public void setIdCalificacion(Integer idCalificacion) {
        this.idCalificacion = idCalificacion;
    }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public ComboSorpresa getCombo() { return combo; }
    public void setCombo(ComboSorpresa combo) { this.combo = combo; }

    public Integer getPuntuacion() { return puntuacion; }
    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
}
