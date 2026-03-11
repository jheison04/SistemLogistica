package com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String id, double combustible, double carga, boolean tieneRefrigeracion) {
        super(id, combustible, carga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {

        double consumo = distancia / 10.0;

        if (tieneRefrigeracion) {
            consumo = consumo * 2;
        }

        setCombustible(getCombustible() - consumo);
    }

}