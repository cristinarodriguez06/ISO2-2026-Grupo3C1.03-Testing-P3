package es.uclm.esi.iso2.dominio;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

class ControladorRiegoTest {
    private ControladorRiego controlador;

    @BeforeEach
    void prepararControlador() {
        controlador = new ControladorRiego();
    }

    // El CSV contiene campos simples sin comas internas y un oráculo explícito.
    static Stream<String[]> filas() throws java.io.IOException {
        var entrada = ControladorRiegoTest.class.getResourceAsStream("/casos.csv");
        try (var lector = new BufferedReader(new InputStreamReader(Objects.requireNonNull(entrada),
                StandardCharsets.UTF_8))) {
            return lector.lines().skip(1).map(linea -> linea.split(",", -1)).toList().stream();
        }
    }

    static Stream<Arguments> casos() throws java.io.IOException {
        return filas().map(f -> Arguments.of(f[0], f[1], f[2], f[3], f[4], f[5], f[6]));
    }

    @ParameterizedTest(name = "{0} {6} => {5}")
    @MethodSource("casos")
    void compruebaCaso(String id, double h, double t, String lluvia, String instante,
                       String esperado, String motivo) {
        var p = lluvia.equals("null") ? null : PrevisionLluvia.valueOf(lluvia);
        var hora = instante.equals("null") ? null : LocalTime.parse(instante);
        if (esperado.equals("ERROR")) {
            assertThrows(IllegalArgumentException.class, () -> new CondicionesAmbientales(h, t, p, hora));
        } else {
            var datos = new CondicionesAmbientales(h, t, p, hora);
            assertEquals(TipoRecomendacion.valueOf(esperado), controlador.recomendarRiego(datos));
        }
    }

    @Test
    void rechazaDatosNulos() {
        assertThrows(IllegalArgumentException.class, () -> controlador.recomendarRiego(null));
    }

    @ParameterizedTest
    @CsvSource({"11:59,false", "12:00,true", "12:01,true", "15:59,true", "16:00,false", "16:01,false"})
    void delimitaInsolacion(LocalTime hora, boolean dentro) {
        if (dentro) {
            assertTrue(controlador.esMaximaInsolacion(hora));
        } else {
            assertFalse(controlador.esMaximaInsolacion(hora));
        }
    }

    // Modelo independiente de las filas observadas. Primero figuran los valores válidos.
    private static final List<List<String>> MODELO = List.of(
        List.of("0", "1", "9", "10", "11", "19", "20", "21", "39", "40", "41", "59", "60", "61", "99", "100", "-1", "101", "NaN", "Infinity", "-Infinity"),
        List.of("-273.15", "-273.14", "4", "5", "6", "24", "25", "26", "-273.16", "NaN", "Infinity", "-Infinity"),
        List.of("SIN_LLUVIA", "LLUVIA_PROXIMAS_24H", "LLUVIA_INMINENTE", "null"),
        List.of("11:59", "12:00", "12:01", "15:59", "16:00", "16:01", "null"));
    private static final int[] VALIDOS = {16, 8, 3, 6};

    @Test
    void verificaCadaUso() throws java.io.IOException {
        try (var datos = filas()) {
            var usos = datos.filter(f -> f[0].startsWith("EU")).toList();
            for (int i = 0; i < MODELO.size(); i++) {
                int columna = i + 1;
                assertEquals(new HashSet<>(MODELO.get(i)),
                        usos.stream().map(f -> f[columna]).collect(java.util.stream.Collectors.toSet()));
            }
        }
    }

    @Test
    void verificaParesDelControladorYDelConstructor() throws java.io.IOException {
        try (var datos = filas()) {
            var pares = datos.filter(f -> f[0].startsWith("PW") || f[0].startsWith("X")).toList();
            verificarPares(pares, false);
            verificarPares(pares.stream().filter(f -> f[0].startsWith("PW")).toList(), true);
        }
    }

    private static List<String> valores(int i, boolean validos) {
        return validos ? MODELO.get(i).subList(0, VALIDOS[i]) : MODELO.get(i);
    }

    // Comparar conjuntos por columnas impide contar dos veces un par repetido.
    private static void verificarPares(List<String[]> filas, boolean validos) {
        for (int i = 0; i < MODELO.size(); i++) {
            for (int j = i + 1; j < MODELO.size(); j++) {
                var requeridos = new HashSet<List<String>>();
                for (String a : valores(i, validos)) {
                    for (String b : valores(j, validos)) {
                        requeridos.add(List.of(a, b));
                    }
                }
                var observados = new HashSet<List<String>>();
                for (var fila : filas) {
                    observados.add(List.of(fila[i + 1], fila[j + 1]));
                }
                assertEquals(requeridos, observados, "Columnas " + i + " y " + j);
            }
        }
    }
}
