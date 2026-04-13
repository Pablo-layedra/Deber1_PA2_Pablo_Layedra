package uce.edu.api.pa2.codigoComida;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VerificarStock {

    public boolean verificar(String producto) {
        System.out.println("Verificando stock del producto...");
        return true; // simulación
    }
}