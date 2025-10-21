// -----------------------------------------------------------------------------
// Trabajo Práctico 6: Colecciones - Universidad (relación bidireccional 1:N)
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.universidad;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores = new ArrayList<>();
    private List<Curso> cursos = new ArrayList<>();

    public Universidad(String nombre) { this.nombre = nombre; }

    public void agregarProfesor(Profesor p) {
        if (p != null && buscarProfesorPorId(p.getId()) == null) {
            profesores.add(p);
        }
    }

    public void agregarCurso(Curso c) {
        if (c != null && buscarCursoPorCodigo(c.getCodigo()) == null) {
            cursos.add(c);
        }
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) if (c.getCodigo().equalsIgnoreCase(codigo)) return c;
        return null;
    }

    public void listarProfesores() {
        if (profesores.isEmpty()) { System.out.println("(Sin profesores)"); return; }
        profesores.forEach(Profesor::mostrarInfo);
    }

    public void listarCursos() {
        if (cursos.isEmpty()) { System.out.println("(Sin cursos)"); return; }
        cursos.forEach(Curso::mostrarInfo);
    }

    // Usa setProfesor del curso (sincroniza ambos lados)
    public boolean asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso c = buscarCursoPorCodigo(codigoCurso);
        Profesor p = buscarProfesorPorId(idProfesor);
        if (c == null || p == null) return false;
        c.setProfesor(p);
        return true;
    }

    // Eliminar curso: romper relación con profesor si existiera
    public boolean eliminarCurso(String codigo) {
        Curso c = buscarCursoPorCodigo(codigo);
        if (c == null) return false;
        c.setProfesor(null); // rompe la asociación bidireccional
        return cursos.remove(c);
    }

    // Eliminar profesor: dejar null los cursos que dictaba
    public boolean eliminarProfesor(String id) {
        Profesor p = buscarProfesorPorId(id);
        if (p == null) return false;
        // dejar sus cursos sin profesor (copio para evitar ConcurrentModification)
        List<Curso> copia = new ArrayList<>(p.getCursos());
        for (Curso c : copia) {
            c.setProfesor(null);
        }
        return profesores.remove(p);
    }

    // Reporte: cantidad de cursos por profesor
    public void reporteCantidadCursosPorProfesor() {
        System.out.println("== Reporte: cantidad de cursos por profesor ==");
        Map<String, Integer> mapa = new HashMap<>();
        for (Profesor p : profesores) {
            mapa.put(p.getNombre(), p.getCursos().size());
        }
        if (mapa.isEmpty()) {
            System.out.println("(Sin datos)");
            return;
        }
        mapa.forEach((nombre, cant) -> System.out.println(nombre + ": " + cant));
    }
}

