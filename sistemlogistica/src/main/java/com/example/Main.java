package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Crear objetos
        CamionDeReparto camion = new CamionDeReparto("C1", 80, 500, true);
        BuqueCarga buque = new BuqueCarga("B1", 90, 2000, 50);

        // Probar setter
        camion.setCombustible(-20);

        System.out.println("Combustible después del setter: " + camion.getCombustible());

        // Crear flota
        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        // Viajar 100km
        for (Transporte t : flota) {

            t.viajar(100);

            t.mostrarDatos();

            System.out.println("--------------");
        }

        // Metodo del buque
        buque.atracarEnPuerto();
    }
}