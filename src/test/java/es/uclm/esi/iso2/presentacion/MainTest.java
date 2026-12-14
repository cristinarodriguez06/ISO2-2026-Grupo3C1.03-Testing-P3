package es.uclm.esi.iso2.presentacion;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void imprimeLasSeisRecomendacionesEnOrden() {
        var original = System.out;
        var salida = new ByteArrayOutputStream();
        try (var consola = new PrintStream(salida, true, UTF_8)) {
            System.setOut(consola);
            Main.main(new String[0]);
        } finally {
            // Restaurar la consola incluso si falla la demostración.
            System.setOut(original);
        }
        assertEquals(List.of(
            "Comprobacion 1: RIEGO_INTENSO",
            "Comprobacion 2: RIEGO_LIGERO",
            "Comprobacion 3: NO_REGAR",
            "Comprobacion 4: DRENAJE_EMERGENCIA",
            "Comprobacion 5: POSPONER_RIEGO",
            "Comprobacion 6: RIEGO_CRITICO"
        ), salida.toString(UTF_8).lines().toList());
    }
}
