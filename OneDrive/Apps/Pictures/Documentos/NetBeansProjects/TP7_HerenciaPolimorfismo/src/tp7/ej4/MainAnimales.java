/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp7.ej4;

public class MainAnimales {
    public static void main(String[] args) {
        Animal[] animales = new Animal[] {
            new Perro("Toby"),
            new Gato("Luna"),
            new Vaca("Margarita")
        };

        System.out.println("Sonidos de los animales:");
        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido(); // Polimorfismo: se ejecuta el método sobrescrito
            System.out.println();
        }
    }
}
