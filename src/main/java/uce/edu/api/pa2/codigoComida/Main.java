package uce.edu.api.pa2.codigoComida;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) {

        Pedido p1 = new Pedido("Carlos", "Hamburguesa", 2);
        pedidoService.procesarPedido(p1);

        Pedido p2 = new Pedido("Ana", "Pizza", 1);
        pedidoService.procesarPedido(p2);

        return 0;
    }
}
