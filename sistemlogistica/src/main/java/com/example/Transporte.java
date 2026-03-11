package com.example;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    // Constructor
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        this.capacidadCarga = capacidadCarga;
    }

    // Getter
    public double getCombustible() {
        return combustible;
    }

    // Setter con validación
    public void setCombustible(double nuevo) {

        if (nuevo < 0) {
            combustible = 0;
        } else if (nuevo > 100) {
            combustible = 100;
        } else {
            combustible = nuevo;
        }
    }

    // Setter capacidad
    public void setCapacidadCarga(double carga) {

        if (carga < 0) {
            System.out.println("Error: la carga no puede ser negativa");
        } else {
            capacidadCarga = carga;
        }
    }

    public String getIdTransporte() {
        return idTransporte;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    // Metodo viajar
    public void viajar(int distancia) {

        double consumo = distancia / 10.0;

        combustible -= consumo;

        if (combustible < 0) {
            combustible = 0;
        }
    }

    // Mostrar datos
    public void mostrarDatos() {
        System.out.println("ID: " + idTransporte);
        System.out.println("Combustible: " + combustible);
        System.out.println("Carga: " + capacidadCarga);
    }
}