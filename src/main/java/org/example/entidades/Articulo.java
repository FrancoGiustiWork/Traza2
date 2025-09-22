package org.example.entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class Articulo implements Serializable {
    protected Long id;
    protected String denominacion;
    protected Double precioVenta;
    protected UnidadMedida unidadMedida;
    protected Categoria categoria;
}