package uce.edu.api.pa2.codigoComida;

public class Pedido {

    private String cliente;
    private String producto;
    private int cantidad;

    public Pedido(String cliente, String producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Pedido() {}

    public String getCliente() {
        return cliente;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
