package com.kerubinesapp.mateogdev.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GastoDto {
    private Long idGasto;
    private String categoria;
    private String descripcion;
    private Long cantidad;
    private String nombreGasto;
    private LocalDate fechaGasto;
    private Double costo;
}
