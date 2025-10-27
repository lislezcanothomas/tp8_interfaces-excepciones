/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp7.ej1;

public class MainVehiculos {
    public static void main(String[] args) {
        Auto miAuto = new Auto("Toyota", "Corolla", 4);

        // Polimorfismo:
        Vehiculo vRef = miAuto;

        System.out.println(miAuto.mostrarInfo()); 
        System.out.println(vRef.mostrarInfo());   
    }
}
