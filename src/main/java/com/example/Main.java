package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 1. Instanciación
        CamionDeReparto camion = new CamionDeReparto("CAM123", 50, 1000, true);
        BuqueCarga buque = new BuqueCarga("BUQ456", 80, 5000, 50);

        // 2. Prueba setter
        camion.setCombustible(-20);
        System.out.println("Combustible camion: " + camion.getCombustible()); // debe ser 0

        // 3. Polimorfismo
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

        // Resultados
        System.out.println("\nDespués de viajar:");
        System.out.println("Camión combustible: " + camion.getCombustible());
        System.out.println("Buque combustible: " + buque.getCombustible());

        // Método propio
        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}