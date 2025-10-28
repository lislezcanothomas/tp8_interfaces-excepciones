/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo {
    public static void main(String[] args) {
        System.out.println("=== TryWithResourcesDemo ===");

        // Mostramos el working dir para ubicar los archivos
        System.out.println("Working dir: " + System.getProperty("user.dir"));

        // 1) Caso OK: leer datos.txt
        leer("datos.txt");

        // 2) Caso ERROR: forzar IOException con un archivo inexistente
        leer("faltante.txt");

        System.out.println("===========================");
    }

    private static void leer(String path) {
        System.out.println("Intentando leer: " + path);
        // try-with-resources: el BufferedReader se cierra solo, aún con excepciones
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linea;
            int count = 0;
            while ((linea = br.readLine()) != null && count < 5) {
                System.out.println("> " + linea);
                count++;
            }
            System.out.println("(Cierre automático de recurso OK)");
        } catch (IOException e) {
            System.out.println("Manejo correcto de IOException: " + e.getMessage());
        }
    }
}
