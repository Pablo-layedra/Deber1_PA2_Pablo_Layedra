package uce.edu.api.pa2.codigoComida;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Random;

@ApplicationScoped
public class GenerarCodigo {

    public String generarCodigo(String cliente) {
        System.out.println("Generando código de pedido...");
        int codigo = 10000 + new Random().nextInt(90000);
        return "PED-" + codigo;
    }
}
