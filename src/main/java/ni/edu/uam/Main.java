package ni.edu.uam;

import ni.edu.uam.modelos.*;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cocina cocina = new Cocina();
        Cajero cajero = new Cajero("Juan", cocina);
        Pedido pedido = new Pedido();


        String clienteNombre = JOptionPane.showInputDialog(null, "Nombre del Cliente:");
        Cliente cliente = new Cliente(clienteNombre != null ? clienteNombre : "Invitado");


        String menu = "Jaguar Coffee \n1. Agregar Producto \n2. Ver Pedido (Factura) \n3. Enviar a Cocina y Procesar \n4. Salir";
        String nombre, precio, cantidad, opcion = "0";

        do {
            opcion = JOptionPane.showInputDialog(null, menu);

            if (opcion == null) break;

            switch (opcion) {
                case "1" -> {
                    nombre = JOptionPane.showInputDialog(null, "Nombre del producto:");
                    precio = JOptionPane.showInputDialog(null, "Precio del producto:");

                    pedido.agregarProducto(new Producto(nombre, Double.parseDouble(precio)));
                    JOptionPane.showMessageDialog(null, "Producto agregado con éxito.");
                }
                case "2" -> {
                    JOptionPane.showMessageDialog(null, "Mostrando resumen del pedido para " + cliente.getNombre());
                }
                case "3" -> {
                    JOptionPane.showMessageDialog(null, "Iniciando proceso de pedido...");

                    cliente.realizarPedido(cajero, pedido);

                    cajero.notificarCliente(cliente);
                }
                case "4" -> {
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                }
                default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        } while (!opcion.equals("4"));
    }

}