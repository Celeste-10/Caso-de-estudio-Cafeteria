package ni.edu.uam.modelos;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void realizarPedido(Cajero cajero, Pedido pedido) {
        System.out.println("Cliente " + nombre + " está realizando un pedido.");
        cajero.recibirPedido(pedido);
    }
}
