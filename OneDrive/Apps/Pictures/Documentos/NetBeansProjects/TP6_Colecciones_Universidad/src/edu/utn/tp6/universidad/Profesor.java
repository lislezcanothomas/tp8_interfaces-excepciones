// -----------------------------------------------------------------------------
// Trabajo Práctico 6: Colecciones - Universidad (relación bidireccional 1:N)
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.universidad;

import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos = new ArrayList<>();

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public List<Curso> getCursos() { return cursos; }

    // Agrega curso si no está y sincroniza el lado del curso
    public void agregarCurso(Curso c) {
        if (c == null) return;
        if (!cursos.contains(c)) {
            cursos.add(c);
        }
        if (c.getProfesor() != this) {
            c.setProfesor(this); // sincroniza curso → profesor
        }
    }

    // Quita curso y sincroniza el lado del curso
    public void eliminarCurso(Curso c) {
        if (c == null) return;
        cursos.remove(c);
        if (c.getProfesor() == this) {
            c.setProfesor(null);
        }
    }

    public void listarCursos() {
        if (cursos.isEmpty()) {
            System.out.println(nombre + " no dicta cursos actualmente.");
            return;
        }
        System.out.println("Cursos de " + nombre + ":");
        for (Curso c : cursos) {
            System.out.println(" - " + c.getCodigo() + " | " + c.getNombre());
        }
    }

    public void mostrarInfo() {
        System.out.println("Profesor{id='" + id + "', nombre='" + nombre +
                "', especialidad='" + especialidad + "', cursos=" + cursos.size() + "}");
    }

    @Override
    public String toString() {
        return nombre + " (" + especialidad + ")";
    }
}
