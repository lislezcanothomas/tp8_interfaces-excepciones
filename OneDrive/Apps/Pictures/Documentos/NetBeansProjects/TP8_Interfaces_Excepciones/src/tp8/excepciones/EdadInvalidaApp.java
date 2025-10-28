/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.excepciones;

public class EdadInvalidaApp {
    public static void main(String[] args) {
        System.out.println("=== EdadInvalidaApp ===");

        probarEdad(25);   // OK
        probarEdad(-5);   // ERROR
        probarEdad(140);  // ERROR

        System.out.println("=======================");
    }

    private static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad + " (debe estar entre 0 y 120)");
        }
    }

    private static void probarEdad(int edad) {
        try {
            validarEdad(edad);
            System.out.println("Edad " + edad + ": válida.");
        } catch (EdadInvalidaException e) {
            System.out.println("Manejo correcto de EdadInvalidaException: " + e.getMessage());
        }
    }
}
