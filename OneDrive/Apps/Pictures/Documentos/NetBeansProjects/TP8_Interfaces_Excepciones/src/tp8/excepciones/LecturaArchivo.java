package tp8.excepciones;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LecturaArchivo {
    public static void main(String[] args) {
        System.out.println("=== LecturaArchivo ===");

        // MOSTRAR el directorio de trabajo (donde buscaremos datos.txt)
        System.out.println("Working dir: " + System.getProperty("user.dir"));

        File ok = new File("datos.txt");           // archivo que SÍ debe existir
        File noExiste = new File("NO_EXISTE.txt"); // archivo que NO existe (provocar error)

        // Caso OK: leer datos.txt
        try (Scanner sc = new Scanner(ok)) {
            System.out.println("Leyendo datos.txt:");
            while (sc.hasNextLine()) {
                System.out.println("> " + sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró datos.txt (crealo en el working dir mostrado arriba).");
        }

        // Caso ERROR: intentar leer NO_EXISTE.txt
        try (Scanner sc = new Scanner(noExiste)) {
            System.out.println("Leyendo NO_EXISTE.txt:");
            while (sc.hasNextLine()) {
                System.out.println("> " + sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Manejo correcto de FileNotFoundException: " + e.getMessage());
        }

        System.out.println("======================");
    }
}
