package org.example.entidades;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true, exclude = {"articuloManufacturadoDetalles", "imagenes"})
public class ArticuloManufacturado extends Articulo {
    private String descripcion;
    private String preparacion;
    private Integer tiempoEstimadoMinutos;

    private Set<ArticuloManufacturadoDetalle> articuloManufacturadoDetalles = new HashSet<>();
    private Set<ImagenArticulo> imagenes = new HashSet<>();

    public ArticuloManufacturado(Long id, String denominacion, Double precioVenta, UnidadMedida unidadMedida, Categoria categoria,
                                 String descripcion, String preparacion, Integer tiempoEstimadoMinutos) {
        super(id, denominacion, precioVenta, unidadMedida, categoria);
        this.descripcion = descripcion;
        this.preparacion = preparacion;
        this.tiempoEstimadoMinutos = tiempoEstimadoMinutos;
    }

    public void addDetalle(ArticuloManufacturadoDetalle detalle) {
        this.articuloManufacturadoDetalles.add(detalle);
    }

    public void addImagen(ImagenArticulo imagen) {
        this.imagenes.add(imagen);
    }
}