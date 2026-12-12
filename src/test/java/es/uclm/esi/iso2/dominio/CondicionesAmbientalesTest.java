package es.uclm.esi.iso2.dominio;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CondicionesAmbientalesTest {
    // Solo cambia una entrada inválida por fila para evitar enmascaramientos.
    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "V1,-1,25,SIN_LLUVIA,12:00", "V2,101,25,SIN_LLUVIA,12:00",
        "V3,NaN,25,SIN_LLUVIA,12:00", "V4,Infinity,25,SIN_LLUVIA,12:00",
        "V5,-Infinity,25,SIN_LLUVIA,12:00", "V6,20,-273.16,SIN_LLUVIA,12:00",
        "V7,20,NaN,SIN_LLUVIA,12:00", "V8,20,Infinity,SIN_LLUVIA,12:00",
        "V9,20,-Infinity,SIN_LLUVIA,12:00", "V10,20,25,,12:00",
        "V11,20,25,SIN_LLUVIA,"
    })
    void rechazaEntradaInvalida(String id, double h, double t, PrevisionLluvia p, LocalTime hora) {
        assertThrows(IllegalArgumentException.class, () -> new CondicionesAmbientales(h, t, p, hora));
    }

    @ParameterizedTest
    @CsvSource({"0,-273.15", "1,-273.14", "99,25", "100,26", "20,25"})
    void conservaDatosValidos(double h, double t) {
        var datos = new CondicionesAmbientales(h, t, PrevisionLluvia.SIN_LLUVIA, LocalTime.NOON);
        assertEquals(h, datos.getHumedad());
        assertEquals(t, datos.getTemperatura());
        assertEquals(PrevisionLluvia.SIN_LLUVIA, datos.getPrevisionLluvia());
        assertEquals(LocalTime.NOON, datos.getHora());
    }
}
