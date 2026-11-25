package es.uclm.esi.iso2.presentacion;

import java.time.LocalTime;

import es.uclm.esi.iso2.dominio.CondicionesAmbientales;
import es.uclm.esi.iso2.dominio.ControladorRiego;
import es.uclm.esi.iso2.dominio.PrevisionLluvia;

public class Main {

    public static void main(String[] args) {

        ControladorRiego controlador = new ControladorRiego();

        // Comprobación 1: Riego intenso
        CondicionesAmbientales datos1 = new CondicionesAmbientales(
            15, 30, PrevisionLluvia.SIN_LLUVIA, LocalTime.of(10, 0)
        );

        // Comprobación 2: Riego ligero
        CondicionesAmbientales datos2 = new CondicionesAmbientales(
            30, 30, PrevisionLluvia.SIN_LLUVIA, LocalTime.of(10, 0)
        );

        // Comprobación 3: No regar
        CondicionesAmbientales datos3 = new CondicionesAmbientales(
            25, 30, PrevisionLluvia.LLUVIA_INMINENTE, LocalTime.of(10, 0)
        );

        // Comprobación 4: Drenaje de emergencia
        CondicionesAmbientales datos4 = new CondicionesAmbientales(
            75, 2, PrevisionLluvia.SIN_LLUVIA, LocalTime.of(10, 0)
        );

        // Comprobación 5: Posponer riego
        CondicionesAmbientales datos5 = new CondicionesAmbientales(
            15, 30, PrevisionLluvia.SIN_LLUVIA, LocalTime.of(14, 0)
        );

        // Comprobación 6: Riego crítico
        CondicionesAmbientales datos6 = new CondicionesAmbientales(
            5, 30, PrevisionLluvia.SIN_LLUVIA, LocalTime.of(14, 0)
        );

        System.out.println("Comprobacion 1: " + controlador.recomendarRiego(datos1));
        System.out.println("Comprobacion 2: " + controlador.recomendarRiego(datos2));
        System.out.println("Comprobacion 3: " + controlador.recomendarRiego(datos3));
        System.out.println("Comprobacion 4: " + controlador.recomendarRiego(datos4));
        System.out.println("Comprobacion 5: " + controlador.recomendarRiego(datos5));
        System.out.println("Comprobacion 6: " + controlador.recomendarRiego(datos6));
    }
}