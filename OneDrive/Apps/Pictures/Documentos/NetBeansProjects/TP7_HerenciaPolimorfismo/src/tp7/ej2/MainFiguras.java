
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp7.ej2;

public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[] {
            new Circulo("Círculo A", 2.5),
            new Rectangulo("Rectángulo B", 3.0, 4.0),
            new Circulo("Círculo C", 1.2)
        };

        double total = 0.0;

        // Polimorfismo: misma llamada, distinta implementación según el tipo real
        for (Figura f : figuras) {
            double area = f.calcularArea();
            total += area;
            System.out.printf("%s - Área: %.2f%n", f.getNombre(), area);
        }

        System.out.printf("Área total: %.2f%n", total);
    }
}
