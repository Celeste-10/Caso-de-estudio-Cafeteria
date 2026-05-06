package ni.edu.uam.modelos;

import javax.swing.*;

public class Cajero {
    private String nombre;
    private Cocina cocina;

    public Cajero(String nombre, Cocina cocina) {
        this.nombre = nombre;
        this.cocina = cocina;
    }

    public void recibirPedido(Pedido pedido) {
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + " está registrando el pedido.");
        enviarACocina(pedido);
    }

    public void enviarACocina(Pedido pedido) {
        System.out.println("Cajero " + nombre + " ha enviado el pedido a cocina.");
        cocina.prepararPedido(pedido, this);
    }
    public void notificarPedidoListo() {
        JOptionPane.showMessageDialog(null, "Notificación para Cajero: ¡La cocina terminó el pedido!");
    }

    public void notificarCliente(Cliente cliente) {
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + " dice: " + cliente.getNombre() + ", su pedido está listo");
    }
}
