package org.example;

import org.example.entidades.*;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public class Main {
    public static void main(String[] args) {
        // Usamos AtomicLong para simular la generación de IDs de una base de datos
        AtomicLong idGenerator = new AtomicLong(0);

        // 1. Crear las categorías
        System.out.println("Creando categorías...");
        Categoria pizzas = new Categoria("Pizzas");
        pizzas.setId(idGenerator.incrementAndGet());
        Categoria sandwich = new Categoria("Sandwich");
        sandwich.setId(idGenerator.incrementAndGet());
        Categoria lomos = new Categoria("Lomos");
        lomos.setId(idGenerator.incrementAndGet());
        Categoria insumos = new Categoria("Insumos");
        insumos.setId(idGenerator.incrementAndGet());

        // 2. Crear unidades de medida
        System.out.println("Creando unidades de medida...");
        UnidadMedida kg = new UnidadMedida(idGenerator.incrementAndGet(), "Kilogramos");
        UnidadMedida lt = new UnidadMedida(idGenerator.incrementAndGet(), "Litros");
        UnidadMedida gr = new UnidadMedida(idGenerator.incrementAndGet(), "Gramos");
        UnidadMedida unidad = new UnidadMedida(idGenerator.incrementAndGet(), "Unidad");

        // 3. Crear artículos insumos usando constructores
        System.out.println("Creando artículos de tipo insumo...");
        ArticuloInsumo sal = new ArticuloInsumo(idGenerator.incrementAndGet(), "Sal", 50.0, gr, insumos, 20.0, 100, 500, true);
        ArticuloInsumo aceite = new ArticuloInsumo(idGenerator.incrementAndGet(), "Aceite", 200.0, lt, insumos, 100.0, 50, 200, true);
        ArticuloInsumo carne = new ArticuloInsumo(idGenerator.incrementAndGet(), "Carne", 1500.0, kg, insumos, 1000.0, 20, 100, true);
        ArticuloInsumo harina = new ArticuloInsumo(idGenerator.incrementAndGet(), "Harina", 150.0, kg, insumos, 80.0, 200, 800, true);

        // 4. Crear imágenes para los artículos manufacturados
        System.out.println("Creando imágenes...");
        ImagenArticulo imgPizza1 = new ImagenArticulo(idGenerator.incrementAndGet(), "HawainaPizza1");
        ImagenArticulo imgPizza2 = new ImagenArticulo(idGenerator.incrementAndGet(), "HawainaPizza2");
        ImagenArticulo imgPizza3 = new ImagenArticulo(idGenerator.incrementAndGet(), "HawainaPizza3");
        ImagenArticulo imgLomo1 = new ImagenArticulo(idGenerator.incrementAndGet(), "LomoCompletoLomo1");
        ImagenArticulo imgLomo2 = new ImagenArticulo(idGenerator.incrementAndGet(), "LomoCompletoLomo2");
        ImagenArticulo imgLomo3 = new ImagenArticulo(idGenerator.incrementAndGet(), "LomoCompletoLomo3");

        // 5. Crear detalles para los artículos manufacturados
        System.out.println("Creando detalles de receta...");
        ArticuloManufacturadoDetalle detallePizza1 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 1, sal);
        ArticuloManufacturadoDetalle detallePizza2 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 2, harina);
        ArticuloManufacturadoDetalle detallePizza3 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 1, aceite);
        ArticuloManufacturadoDetalle detalleLomo1 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 1, sal);
        ArticuloManufacturadoDetalle detalleLomo2 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 1, aceite);
        ArticuloManufacturadoDetalle detalleLomo3 = new ArticuloManufacturadoDetalle(idGenerator.incrementAndGet(), 1, carne);

        // 6. Crear artículos manufacturados usando constructores
        System.out.println("Creando artículos manufacturados...");
        ArticuloManufacturado pizzaHawaina = new ArticuloManufacturado(idGenerator.incrementAndGet(), "Pizza Hawaina", 2500.0, unidad, pizzas,
                "Una pizza exótica y deliciosa", "Hornear a 200 grados", 25);

        // Relacionar imágenes y detalles con la pizza
        pizzaHawaina.addImagen(imgPizza1);
        pizzaHawaina.addImagen(imgPizza2);
        pizzaHawaina.addImagen(imgPizza3);
        pizzaHawaina.addDetalle(detallePizza1);
        pizzaHawaina.addDetalle(detallePizza2);
        pizzaHawaina.addDetalle(detallePizza3);

        ArticuloManufacturado lomoCompleto = new ArticuloManufacturado(idGenerator.incrementAndGet(), "Lomo Completo", 3500.0, unidad, lomos,
                "Un lomo con todo lo que te gusta", "Cocinar a la plancha", 20);

        // Relacionar imágenes y detalles con el lomo
        lomoCompleto.addImagen(imgLomo1);
        lomoCompleto.addImagen(imgLomo2);
        lomoCompleto.addImagen(imgLomo3);
        lomoCompleto.addDetalle(detalleLomo1);
        lomoCompleto.addDetalle(detalleLomo2);
        lomoCompleto.addDetalle(detalleLomo3);

        // Guardamos las entidades en colecciones para simular una base de datos
        Set<Categoria> todasLasCategorias = new HashSet<>();
        todasLasCategorias.add(pizzas);
        todasLasCategorias.add(sandwich);
        todasLasCategorias.add(lomos);
        todasLasCategorias.add(insumos);

        Set<ArticuloInsumo> todosLosInsumos = new HashSet<>();
        todosLosInsumos.add(sal);
        todosLosInsumos.add(aceite);
        todosLosInsumos.add(carne);
        todosLosInsumos.add(harina);

        Set<ArticuloManufacturado> todosLosManufacturados = new HashSet<>();
        todosLosManufacturados.add(pizzaHawaina);
        todosLosManufacturados.add(lomoCompleto);

        // --- RESULTADOS DE EJECUCIÓN ---
        System.out.println("\n---------- RESULTADOS ----------");

        // Mostrar todas las categorías
        System.out.println("\n1. TODAS LAS CATEGORÍAS:");
        for (Categoria cat : todasLasCategorias) {
            System.out.println("- " + cat);
        }

        // Mostrar todos los artículos que son insumos
        System.out.println("\n2. TODOS LOS ARTÍCULOS INSUMOS:");
        for (ArticuloInsumo ins : todosLosInsumos) {
            System.out.println("- " + ins);
        }

        // Mostrar todos los artículos que son manufacturados
        System.out.println("\n3. TODOS LOS ARTÍCULOS MANUFACTURADOS:");
        for (ArticuloManufacturado man : todosLosManufacturados) {
            System.out.println("- " + man);
        }

        // Buscar un Artículo Manufacturado por Id
        System.out.println("\n4. BUSCAR ARTÍCULO MANUFACTURADO POR ID:");
        Long idABuscar = pizzaHawaina.getId();
        System.out.println("Buscando artículo con ID: " + idABuscar);
        ArticuloManufacturado encontrado = null;
        for (ArticuloManufacturado man : todosLosManufacturados) {
            if (man.getId().equals(idABuscar)) {
                encontrado = man;
                break;
            }
        }
        System.out.println("Encontrado: " + (encontrado != null ? encontrado : "Ninguno"));

        // Actualizar un Artículo Manufacturado por Id
        System.out.println("\n5. ACTUALIZAR ARTÍCULO MANUFACTURADO POR ID:");
        Long idAActualizar = lomoCompleto.getId();
        System.out.println("Actualizando artículo con ID: " + idAActualizar);
        System.out.println("Valor original: " + lomoCompleto);
        lomoCompleto.setDescripcion("Un lomo súper completo con papas");
        lomoCompleto.setPrecioVenta(3800.0);
        System.out.println("Valor actualizado: " + lomoCompleto);

        // Eliminar un Artículo Manufacturado por Id
        System.out.println("\n6. ELIMINAR ARTÍCULO MANUFACTURADO POR ID:");
        Long idAEliminar = pizzaHawaina.getId();
        System.out.println("Eliminando artículo con ID: " + idAEliminar);
        boolean eliminado = todosLosManufacturados.removeIf(a -> a.getId().equals(idAEliminar));
        if (eliminado) {
            System.out.println("Artículo eliminado con éxito.");
        } else {
            System.out.println("No se encontró el artículo para eliminar.");
        }

        System.out.println("\nArtículos manufacturados restantes:");
        for (ArticuloManufacturado man : todosLosManufacturados) {
            System.out.println("- " + man);
        }
    }
}
