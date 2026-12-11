package com.sena.controllabs.entity;

public class Entrega {
    
package com.sena.controllabs.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "entregas", schema = "food_rescate")
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega")
    private Integer idEntrega;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @Column(name = "tipo_entrega", length = 50)
    private String tipoEntrega;

    @Column(name = "estado_entrega", length = 50)
    private String estadoEntrega;

    public Entrega() {}

    public Integer getIdEntrega() { return idEntrega; }
    public void setIdEntrega(Integer idEntrega) {
        this.idEntrega = idEntrega;
    }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public String getTipoEntrega() { return tipoEntrega; }
    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public String getEstadoEntrega() { return estadoEntrega; }
    public void setEstadoEntrega(String estadoEntrega) {
        this.estadoEntrega = estadoEntrega;
    }
}
}
