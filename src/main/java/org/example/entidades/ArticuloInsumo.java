package org.example.entidades;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
public class ArticuloInsumo extends Articulo {
    private Double precioCompra;
    private Integer stockActual;
    private Integer stockMaximo;
    private Boolean esParaElaborar;

    public ArticuloInsumo(Long id, String denominacion, Double precioVenta, UnidadMedida unidadMedida, Categoria categoria,
                          Double precioCompra, Integer stockActual, Integer stockMaximo, Boolean esParaElaborar) {
        super(id, denominacion, precioVenta, unidadMedida, categoria);
        this.precioCompra = precioCompra;
        this.stockActual = stockActual;
        this.stockMaximo = stockMaximo;
        this.esParaElaborar = esParaElaborar;
    }
}