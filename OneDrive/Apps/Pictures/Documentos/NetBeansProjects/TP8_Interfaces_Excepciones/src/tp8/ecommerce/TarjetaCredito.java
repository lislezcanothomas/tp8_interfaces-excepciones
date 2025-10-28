/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.ecommerce;

public class TarjetaCredito implements PagoConDescuento {
    private final double porcentajeDescuento;

    public TarjetaCredito(double porcentajeDescuento) {
        if (porcentajeDescuento < 0 || porcentajeDescuento > 1) {
            throw new IllegalArgumentException("Porcentaje de descuento inválido.");
        }
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * (1.0 - porcentajeDescuento);
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta de Crédito por $" + String.format("%.2f", monto));
        return true;
    }

    @Override
    public String medio() {
        return "Tarjeta de Crédito (" + (int)(porcentajeDescuento * 100) + "% OFF)";
    }
}
