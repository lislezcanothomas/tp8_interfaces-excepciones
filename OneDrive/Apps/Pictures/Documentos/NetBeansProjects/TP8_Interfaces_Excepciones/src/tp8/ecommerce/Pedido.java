/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.ecommerce;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido implements Pagable {
    private final List<Producto> productos = new ArrayList<>();
    private final Cliente cliente;
    private EstadoPedido estado = EstadoPedido.CREADO;
    private Pago estrategiaPago;

    public Pedido(Cliente cliente) {
        this.cliente = Objects.requireNonNull(cliente, "El pedido debe tener un cliente.");
    }

    public void agregarProducto(Producto p) {
        if (p == null) throw new IllegalArgumentException("Producto null.");
        productos.add(p);
    }

    public List<Producto> getProductos() { return List.copyOf(productos); }
    public Cliente getCliente() { return cliente; }
    public EstadoPedido getEstado() { return estado; }

    public void setEstrategiaPago(Pago estrategiaPago) { this.estrategiaPago = estrategiaPago; }

    @Override
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::calcularTotal).sum();
    }

    public boolean pagar() {
        if (productos.isEmpty()) throw new IllegalStateException("No se puede pagar un pedido sin productos.");
        if (estrategiaPago == null) throw new IllegalStateException("No hay estrategia de pago definida.");

        double total = calcularTotal();
        if (estrategiaPago instanceof PagoConDescuento pagoDesc) {
            total = pagoDesc.aplicarDescuento(total);
        }

        boolean ok = estrategiaPago.procesarPago(total);
        if (ok) cambiarEstado(EstadoPedido.PAGADO);
        return ok;
    }

    public void cambiarEstado(EstadoPedido nuevo) {
        this.estado = nuevo;
        notificarCambioEstado();
    }

    private void notificarCambioEstado() {
        String msg = "Tu pedido cambió a estado: " + estado;
        cliente.notificar(msg);
    }

    @Override
    public String toString() {
        return "Pedido de " + cliente + " | Estado: " + estado +
               " | Ítems: " + productos.size() + " | Total: $" + String.format("%.2f", calcularTotal());
    }
}
