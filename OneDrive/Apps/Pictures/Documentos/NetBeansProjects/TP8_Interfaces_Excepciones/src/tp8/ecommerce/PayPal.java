/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.ecommerce;

public class PayPal implements Pago {
    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal por $" + String.format("%.2f", monto));
        return true;
    }
    @Override
    public String medio() { return "PayPal"; }
}
