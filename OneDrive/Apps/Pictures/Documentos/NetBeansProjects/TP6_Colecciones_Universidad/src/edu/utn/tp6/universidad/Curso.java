// -----------------------------------------------------------------------------
// Trabajo Práctico 6: Colecciones - Universidad (relación bidireccional 1:N)
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.universidad;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; // puede ser null

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }

    // Setea/cambia profesor asegurando la coherencia en ambos lados
    public void setProfesor(Profesor nuevo) {
        if (this.profesor == nuevo) return; // nada que hacer

        // 1) si había profesor previo, quitar este curso de su lista
        Profesor anterior = this.profesor;
        this.profesor = null; // evita bucles durante la sincronización
        if (anterior != null) {
            anterior.getCursos().remove(this);
        }

        // 2) asignar nuevo y asegurar que el curso esté en su lista
        this.profesor = nuevo;
        if (nuevo != null && !nuevo.getCursos().contains(this)) {
            nuevo.getCursos().add(this);
        }
    }

    public void mostrarInfo() {
        String prof = (profesor == null) ? "Sin profesor" : profesor.getNombre();
        System.out.println("Curso{codigo='" + codigo + "', nombre='" + nombre +
                "', profesor='" + prof + "'}");
    }

    @Override
    public String toString() {
        String prof = (profesor == null) ? "Sin profesor" : profesor.getNombre();
        return codigo + " - " + nombre + " (" + prof + ")";
    }
}
