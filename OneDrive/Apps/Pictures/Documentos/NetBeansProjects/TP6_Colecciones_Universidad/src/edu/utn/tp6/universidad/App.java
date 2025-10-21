
// Trabajo Práctico 6: Colecciones - Universidad (relación bidireccional 1:N)
// Materia: Programación II (UTN - TUPaD)
// Autora: Lis Araceli Lezcano Thomas
// -----------------------------------------------------------------------------
package edu.utn.tp6.universidad;

public class App {
    public static void main(String[] args) {

        Universidad utn = new Universidad("UTN TUPaD");

        // 1) Crear al menos 3 profesores y 5 cursos
        Profesor p1 = new Profesor("P001", "Ada Lovelace", "Algoritmos");
        Profesor p2 = new Profesor("P002", "Alan Turing", "Teoría de la Computación");
        Profesor p3 = new Profesor("P003", "Barbara Liskov", "Ingeniería de Software");

        Curso c1 = new Curso("PRG1", "Programación I");
        Curso c2 = new Curso("PRG2", "Programación II");
        Curso c3 = new Curso("BD1", "Bases de Datos I");
        Curso c4 = new Curso("SOP", "Sistemas Operativos");
        Curso c5 = new Curso("ING", "Ingeniería de Software");

        // 2) Agregar profesores y cursos a la universidad
        utn.agregarProfesor(p1);
        utn.agregarProfesor(p2);
        utn.agregarProfesor(p3);

        utn.agregarCurso(c1);
        utn.agregarCurso(c2);
        utn.agregarCurso(c3);
        utn.agregarCurso(c4);
        utn.agregarCurso(c5);

        // 3) Asignar profesores a cursos
        System.out.println("\n== 3) Asignaciones ==");
        utn.asignarProfesorACurso("PRG1", "P001");
        utn.asignarProfesorACurso("PRG2", "P001");
        utn.asignarProfesorACurso("BD1",  "P002");
        utn.asignarProfesorACurso("SOP",  "P002");
        utn.asignarProfesorACurso("ING",  "P003");

        // 4) Listar cursos con profesor y profesores con cursos
        System.out.println("\n== 4) Listados ==");
        System.out.println("-- Cursos --");
        utn.listarCursos();
        System.out.println("-- Profesores --");
        utn.listarProfesores();
        p1.listarCursos();
        p2.listarCursos();
        p3.listarCursos();

        // 5) Cambiar el profesor de un curso y verificar sincronización
        System.out.println("\n== 5) Reasignación: PRG2 pasa a P003 ==");
        utn.asignarProfesorACurso("PRG2", "P003");
        utn.listarCursos();
        p1.listarCursos();
        p3.listarCursos();

        // 6) Remover un curso y confirmar que ya no queda en la lista del profe
        System.out.println("\n== 6) Eliminar curso BD1 ==");
        utn.eliminarCurso("BD1");
        utn.listarCursos();
        p2.listarCursos(); // ya no debe contener BD1

        // 7) Remover un profesor y dejar profesor = null en sus cursos
        System.out.println("\n== 7) Eliminar profesor P003 (Liskov) ==");
        utn.eliminarProfesor("P003");
        utn.listarProfesores();
        // Verificamos cursos que tenía P003
        utn.listarCursos(); // Los cursos de P003 deben quedar con "Sin profesor"

        // 8) Reporte: cantidad de cursos por profesor
        System.out.println("\n== 8) Reporte cantidad de cursos por profesor ==");
        utn.reporteCantidadCursosPorProfesor();

        System.out.println("\n== FIN ==");
    }
}

