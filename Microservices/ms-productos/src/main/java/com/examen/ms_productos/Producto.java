package com.examen.ms_productos;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq")
    @SequenceGenerator(name = "producto_seq", sequenceName = "producto_seq", allocationSize = 50)
    private Integer id;

    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String estado;
    private Date fechaCreacion;

    @PrePersist
    public void prePersist() {
        if (stock == null) {
            stock = 0;
        }
        if (estado == null) {
            estado = "ACTIVO";
        }
        if (fechaCreacion == null) {
            fechaCreacion = new Date();
        }
    }
}