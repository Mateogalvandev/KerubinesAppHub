package com.kerubinesapp.mateogdev.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.val;

import java.util.List;

import static org.hibernate.internal.util.collections.CollectionHelper.listOf;

@Data
@NoArgsConstructor
public class ItemVentaDto {
    private Long productoId;
    private int cantidad;
    private Double precioUnitario;

    public ItemVentaDto(Long productoId, int cantidad, Double precioUnitario) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }
    // Puedes añadir otros campos si los necesitas en el frontend,
    // pero no el objeto Producto completo para simplificar.


}
