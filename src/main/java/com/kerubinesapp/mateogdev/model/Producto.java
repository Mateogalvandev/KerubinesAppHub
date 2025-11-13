    package com.kerubinesapp.mateogdev.model;

    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.time.LocalDate;
    import java.util.ArrayList;
    import java.util.List;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    public class Producto {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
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

        @OneToMany(mappedBy = "producto", orphanRemoval = true)
        private List<ItemVenta> itemsVenta = new ArrayList<>();


        public Producto(LocalDate fechaIngreso, String nombreProducto, String seccion, String talla, String color, String descripcion, Double costo, Double costoMayorista, Double embajale, Double transporte, Long stock) {
            this.fechaIngreso = fechaIngreso;
            this.nombreProducto = nombreProducto;
            this.seccion = seccion;
            this.talla = talla;
            this.color = color;
            this.descripcion = descripcion;
            this.costo = costo;
            this.costoMayorista = costoMayorista;
            this.embajale = embajale;
            this.transporte = transporte;
            this.stock = stock;
        }

        public Producto(String nombreProducto, String talla, String color, String descripcion, Double costo, Long stock) {
            this.nombreProducto = nombreProducto;
            this.talla = talla;
            this.color = color;
            this.descripcion = descripcion;
            this.costo = costo;
            this.stock = stock;
        }

        @Override
        public String toString() {
            return "Producto{" +
                    "idProducto=" + idProducto +
                    ", nombreProducto='" + nombreProducto + '\'' +
                    ", talla='" + talla + '\'' +
                    ", color='" + color + '\'' +
                    ", costo=" + costo +
                    ", stock=" + stock;
        }

    }
