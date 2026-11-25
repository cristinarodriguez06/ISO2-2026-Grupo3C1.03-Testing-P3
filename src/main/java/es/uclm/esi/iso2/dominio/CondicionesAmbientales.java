
package es.uclm.esi.iso2.dominio;

import java.time.LocalTime;

public class CondicionesAmbientales {

    private final double humedad;
    private final double temperatura;
    private final PrevisionLluvia previsionLluvia;
    private final LocalTime hora;

    public CondicionesAmbientales(double humedad,
                                  double temperatura,
                                  PrevisionLluvia previsionLluvia,
                                  LocalTime hora) {

        if (!Double.isFinite(humedad)) {
            throw new IllegalArgumentException(
                "La humedad debe ser un número finito");
        }

        if (humedad < 0 || humedad > 100) {
            throw new IllegalArgumentException(
                "La humedad debe estar entre 0 y 100");
        }

        if (!Double.isFinite(temperatura)) {
            throw new IllegalArgumentException(
                "La temperatura debe ser un número finito");
        }

        if (temperatura < -273.15) {
            throw new IllegalArgumentException(
                "Temperatura no válida");
        }

        if (previsionLluvia == null) {
            throw new IllegalArgumentException(
                "La previsión de lluvia no puede ser nula");
        }

        if (hora == null) {
            throw new IllegalArgumentException(
                "La hora no puede ser nula");
        }

        this.humedad = humedad;
        this.temperatura = temperatura;
        this.previsionLluvia = previsionLluvia;
        this.hora = hora;
    }

    public double getHumedad() {
        return humedad;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public PrevisionLluvia getPrevisionLluvia() {
        return previsionLluvia;
    }

    public LocalTime getHora() {
        return hora;
    }
}
