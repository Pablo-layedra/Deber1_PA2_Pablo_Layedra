package uce.edu.api.pa2.codigoComida;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    @Inject
    private VerificarStock verificador;

    @Inject
    private GenerarCodigo generador;

    public void procesarPedido(Pedido pedido) {

        System.out.println("\n=== INICIANDO PEDIDO: " + pedido.getCliente().toUpperCase() + " ===");

        boolean disponible = verificador.verificar(pedido.getProducto());

        if (disponible) {
            String codigo = generador.generarCodigo(pedido.getCliente());

            System.out.println("Pedido confirmado!");
            System.out.println("Producto: " + pedido.getProducto());
            System.out.println("Cantidad: " + pedido.getCantidad());
            System.out.println("Código de pedido: " + codigo);
        } else {
            System.out.println("Pedido rechazado por falta de stock.");
        }
    }
}
