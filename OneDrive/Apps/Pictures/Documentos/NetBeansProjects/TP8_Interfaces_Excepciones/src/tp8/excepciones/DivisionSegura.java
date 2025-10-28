/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.excepciones;

public class DivisionSegura {
    public static void main(String[] args) {
        System.out.println("=== DivisionSegura ===");
        int a = 10, bOk = 2, bErr = 0;

        try {
            System.out.println("Caso OK: " + a + " / " + bOk + " = " + (a / bOk));
        } catch (ArithmeticException e) {
            System.out.println("Error inesperado caso OK: " + e.getMessage());
        }

        try {
            System.out.println("Caso ERROR: " + a + " / " + bErr + " = " + (a / bErr));
        } catch (ArithmeticException e) {
            System.out.println("Manejo correcto de ArithmeticException: " + e.getMessage());
        }
        System.out.println("======================");
    }
}
