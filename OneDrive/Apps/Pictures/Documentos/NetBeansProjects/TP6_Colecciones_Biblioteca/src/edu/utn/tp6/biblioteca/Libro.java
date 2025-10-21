// -----------------------------------------------------------------------------
// Trabajo Práctico 6: Colecciones - Biblioteca y Libros
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.biblioteca;

public class Libro {
    private String isbn;
    private String titulo;
    private int anioPublicacion;
    private Autor autor;

    public Libro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public Autor getAutor() { return autor; }

    public void mostrarInfo() {
        System.out.println("Libro: " + titulo + " | ISBN: " + isbn +
                " | Año: " + anioPublicacion + " | Autor: " + autor);
    }

    @Override
    public String toString() {
        return titulo + " (" + anioPublicacion + ") - " + autor;
    }
}

