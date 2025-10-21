// -----------------------------------------------------------------------------
// Trabajo Práctico 6: Colecciones - Biblioteca y Libros
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.biblioteca;

import java.util.List;

public class App {
    public static void main(String[] args) {

        // 1) Crear biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca UTN");

        // 2) Crear autores
        Autor autor1 = new Autor("A001", "Julio Cortázar", "Argentina");
        Autor autor2 = new Autor("A002", "Isabel Allende", "Chile");
        Autor autor3 = new Autor("A003", "Haruki Murakami", "Japón");

        // 3) Agregar 5 libros
        biblioteca.agregarLibro("L001", "Rayuela", 1963, autor1);
        biblioteca.agregarLibro("L002", "Cuentos de Cronopios", 1962, autor1);
        biblioteca.agregarLibro("L003", "La casa de los espíritus", 1982, autor2);
        biblioteca.agregarLibro("L004", "Tokio Blues", 1987, autor3);
        biblioteca.agregarLibro("L005", "Kafka en la orilla", 2002, autor3);

        // 4) Listar todos los libros
        System.out.println("\n==== 4) Listar todos los libros ====");
        biblioteca.listarLibros();

        // 5) Buscar un libro por ISBN
        System.out.println("\n==== 5) Buscar libro L003 ====");
        Libro buscado = biblioteca.buscarLibroPorIsbn("L003");
        if (buscado != null) buscado.mostrarInfo();

        // 6) Filtrar por año específico
        System.out.println("\n==== 6) Libros publicados en 1987 ====");
        List<Libro> anio1987 = biblioteca.filtrarLibrosPorAnio(1987);
        anio1987.forEach(Libro::mostrarInfo);

        // 7) Eliminar un libro por ISBN
        System.out.println("\n==== 7) Eliminar L002 ====");
        boolean eliminado = biblioteca.eliminarLibro("L002");
        System.out.println("Eliminado: " + eliminado);
        biblioteca.listarLibros();

        // 8) Mostrar cantidad total de libros
        System.out.println("\n==== 8) Total de libros ====");
        System.out.println("Cantidad total: " + biblioteca.obtenerCantidadLibros());

        // 9) Listar autores de los libros disponibles
        System.out.println("\n==== 9) Autores disponibles ====");
        biblioteca.mostrarAutoresDisponibles();

        System.out.println("\n==== FIN ====");
    }
}
