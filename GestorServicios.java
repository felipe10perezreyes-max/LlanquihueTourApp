package com.actividad.llanquihuetourapp;

public class GestorServicios {

    public ServicioTuristico[] crearServiciosDePrueba() {
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores de Frutillar", 4.0, 3);
        RutaGastronomica ruta2 = new RutaGastronomica("Cocina Sureña Puerto Varas", 5.5, 4);

        PaseoLacustre paseo1 = new PaseoLacustre("Travesía Lago Llanquihue", 3.0, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación Santos Lugares", 6.0, "Lancha turística");

        ExcursionCultural excursion1 = new ExcursionCultural("Colonización Alemana", 4.5, "Museo Colonial Alemán");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio de Llanquihue", 3.5, "Estación y Muelle Histórico");

        return new ServicioTuristico[]{
            ruta1, ruta2,
            paseo1, paseo2,
            excursion1, excursion2
        };
    }
}
