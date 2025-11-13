package com.kerubinesapp.mateogdev.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDto {
    private Long idProducto;
    private LocalDate fechaIngreso;
    private String nombreProducto;
    private String seccion;
    private String talla;
    private String color;
    private String descripcion;
    private Double costo;
    private Double costoMayorista;
    private Double embajale;
    private Double transporte;
    private Long stock;

}
