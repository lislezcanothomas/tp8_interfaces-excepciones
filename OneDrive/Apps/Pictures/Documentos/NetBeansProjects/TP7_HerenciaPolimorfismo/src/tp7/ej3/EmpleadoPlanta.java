/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp7.ej3;

public class EmpleadoPlanta extends Empleado {
    private final double salarioBase;
    private final double bonoAntiguedad;

    public EmpleadoPlanta(String nombre, double salarioBase, double bonoAntiguedad) {
        super(nombre);
        this.salarioBase = salarioBase;
        this.bonoAntiguedad = bonoAntiguedad;
    }

    @Override
    public double calcularSueldo() {
        return salarioBase + bonoAntiguedad;
    }
}
