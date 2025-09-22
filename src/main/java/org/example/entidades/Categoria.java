package org.example.entidades;

import lombok.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"articulos", "subCategorias"})
public class Categoria implements Serializable {
    protected Long id;
    private String denominacion;
    private Set<Articulo> articulos = new HashSet<>();
    private Set<Categoria> subCategorias = new HashSet<>();

    public Categoria(String denominacion) {
        this.denominacion = denominacion;
    }
}