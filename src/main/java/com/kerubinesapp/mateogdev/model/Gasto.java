package com.kerubinesapp.mateogdev.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Gasto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGasto;
    private String categoria;
    private String descripcion;
    private Long cantidad;
    private String nombreGasto;
    private LocalDate fechaGasto;
    private Double costo;

    public Gasto(String categoria, String descripcion, Long cantidad, String nombreGasto, LocalDate fechaGasto, Double costo) {
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.nombreGasto = nombreGasto;
        this.fechaGasto = fechaGasto;
        this.costo = costo;
    }
}
