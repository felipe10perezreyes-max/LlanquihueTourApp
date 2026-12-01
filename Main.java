package com.actividad.llanquihuetourapp;

public class Main {

    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        ServicioTuristico[] servicios = gestor.crearServiciosDePrueba();

        System.out.println("=== SERVICIOS TURÍSTICOS - LLANQUIHUE TOUR ===");
        for (int i = 0; i < servicios.length; i++) {
            System.out.println(servicios[i].toString());
        }
    }
}
