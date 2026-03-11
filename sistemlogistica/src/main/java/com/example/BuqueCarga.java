package com.example;

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String id, double combustible, double carga, int contenedores) {
        super(id, combustible, carga);
        this.cantidadContenedores = contenedores;
    }

    public void atracarEnPuerto() {

        System.out.println("El transporte " + getIdTransporte() + " está listo para descarga.");
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Contenedores: " + cantidadContenedores);

        double costoViaje = getCapacidadCarga() * 5;

        System.out.println("Costo del viaje: " + costoViaje + " USD");
    }
}