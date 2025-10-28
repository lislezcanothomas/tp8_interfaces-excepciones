/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.ecommerce;

public class MainDemo {
    public static void main(String[] args) {
        System.out.println("=== DEMO E-COMMERCE (Interfaces) ===");

        Cliente cli = new Cliente("Lis Lezcano", "lislezcanothomas@gmail.com");

        // Pedido 1: PayPal sin descuento
        Pedido pedido = new Pedido(cli);
        pedido.agregarProducto(new Producto("Auriculares", 39.99));
        pedido.agregarProducto(new Producto("Mouse", 19.50));
        pedido.agregarProducto(new Producto("Teclado", 45.00));

        System.out.println(pedido);
        pedido.setEstrategiaPago(new PayPal());
        boolean pagado = pedido.pagar();
        System.out.println("Pago con " + pedido.getEstado() + " | Método: " + new PayPal().medio() + " | Resultado: " + (pagado ? "OK" : "FALLÓ"));
        System.out.println(pedido);

        pedido.cambiarEstado(EstadoPedido.ENVIADO);
        pedido.cambiarEstado(EstadoPedido.ENTREGADO);

        // Pedido 2: Tarjeta con 10% OFF
        Pedido pedido2 = new Pedido(cli);
        pedido2.agregarProducto(new Producto("Notebook", 1200));
        pedido2.agregarProducto(new Producto("Funda", 30));

        pedido2.setEstrategiaPago(new TarjetaCredito(0.10));
        System.out.println(pedido2);
        boolean pagado2 = pedido2.pagar();
        System.out.println("Pago con Tarjeta: " + (pagado2 ? "OK" : "FALLÓ"));
        System.out.println(pedido2);

        System.out.println("=== FIN DEMO ===");
    }
}
