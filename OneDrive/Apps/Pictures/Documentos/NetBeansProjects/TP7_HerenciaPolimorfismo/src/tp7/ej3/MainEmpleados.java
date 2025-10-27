/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp7.ej3;

public class MainEmpleados {
    public static void main(String[] args) {
        Empleado[] empleados = new Empleado[] {
            new EmpleadoPlanta("Ana", 120000, 15000),
            new EmpleadoTemporal("Luis", 2500, 40),
            new EmpleadoPlanta("Carla", 130000, 10000),
            new EmpleadoTemporal("Diego", 2800, 35)
        };

        System.out.println("Listado de empleados y sus sueldos:");
        double total = 0;

        for (Empleado e : empleados) {
            double sueldo = e.calcularSueldo();
            total += sueldo;
            System.out.printf("%s - Sueldo: $%.2f%n", e.getNombre(), sueldo);

            // Clasificación con instanceof
            if (e instanceof EmpleadoPlanta) {
                System.out.println("  → Tipo: Empleado de Planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("  → Tipo: Empleado Temporal");
            }
        }

        System.out.printf("%nTotal en sueldos: $%.2f%n", total);
    }
}
