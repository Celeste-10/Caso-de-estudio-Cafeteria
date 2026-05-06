package ni.edu.uam.modelos;

import javax.swing.*;

public class Cocina {
    private Cajero cajero;

    public Cocina() {
    }

    public void prepararPedido(Pedido pedido, Cajero cajero) {
        pedido.cambiarEstado("En preparación");

        JOptionPane.showMessageDialog(null, "La cocina está preparando los productos...");

        pedido.cambiarEstado("Listo");
        cajero.notificarPedidoListo();
    }
}
