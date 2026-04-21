package com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {
        double consumo;

        if (tieneRefrigeracion) {
            consumo = (distancia / 10.0) * 2; // doble consumo
        } else {
            consumo = distancia / 10.0;
        }

        double nuevo = getCombustible() - consumo;

        if (nuevo < 0) nuevo = 0;

        setCombustible(nuevo);
    }
}