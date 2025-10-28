/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.excepciones;

public class TextoANumero {
    public static void main(String[] args) {
        System.out.println("=== TextoANumero ===");
        String ok = "123";
        String err = "abc";

        try {
            int n = Integer.parseInt(ok);
            System.out.println("Caso OK: \"" + ok + "\" -> " + n);
        } catch (NumberFormatException e) {
            System.out.println("Error inesperado caso OK: " + e.getMessage());
        }

        try {
            int n = Integer.parseInt(err);
            System.out.println("Caso ERROR: \"" + err + "\" -> " + n);
        } catch (NumberFormatException e) {
            System.out.println("Manejo correcto de NumberFormatException: \"" + err + "\" no es entero.");
        }
        System.out.println("=====================");
    }
}
