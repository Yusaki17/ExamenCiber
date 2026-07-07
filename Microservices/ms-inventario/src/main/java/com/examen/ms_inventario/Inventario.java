package com.examen.ms_inventario;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "inventario")
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "inventario_seq")
    @SequenceGenerator(name = "inventario_seq", sequenceName = "inventario_seq", allocationSize = 50)
    private Integer id;

    private Integer productoId;
    private Integer ubicacionId;
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer stockMaximo;
    private Date fechaActualizacion;

    @PrePersist
    public void prePersist() {
        if (stockActual == null) {
            stockActual = 0;
        }
        if (stockMinimo == null) {
            stockMinimo = 0;
        }
        if (stockMaximo == null) {
            stockMaximo = 100;
        }
        if (fechaActualizacion == null) {
            fechaActualizacion = new Date();
        }
    }
}