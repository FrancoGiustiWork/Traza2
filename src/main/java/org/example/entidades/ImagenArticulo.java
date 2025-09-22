package org.example.entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenArticulo implements Serializable {
    protected Long id;
    private String denominacion;
}
