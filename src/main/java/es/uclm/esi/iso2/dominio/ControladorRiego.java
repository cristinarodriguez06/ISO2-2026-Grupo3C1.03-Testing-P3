package es.uclm.esi.iso2.dominio;

import java.time.LocalTime;

public class ControladorRiego {

    public TipoRecomendacion recomendarRiego(
            CondicionesAmbientales datos) {

        if (datos == null) {
            throw new IllegalArgumentException(
                "Las condiciones ambientales no pueden ser nulas");
        }

        double humedad = datos.getHumedad();
        double temperatura = datos.getTemperatura();
        PrevisionLluvia lluvia = datos.getPrevisionLluvia();

        boolean maximaInsolacion =
            esMaximaInsolacion(datos.getHora());

        // Drenaje de emergencia
        if (humedad > 60 && temperatura < 5) {
            return TipoRecomendacion.DRENAJE_EMERGENCIA;
        }

        // No regar por lluvia inminente
        if (humedad < 40 &&
            lluvia == PrevisionLluvia.LLUVIA_INMINENTE) {

            return TipoRecomendacion.NO_REGAR;
        }

        // Riego crítico
        if (maximaInsolacion && humedad < 10) {
            return TipoRecomendacion.RIEGO_CRITICO;
        }

        // Riego intenso
        if (humedad < 20 &&
            temperatura > 25 &&
            lluvia == PrevisionLluvia.SIN_LLUVIA) {

            if (maximaInsolacion) {
                return TipoRecomendacion.POSPONER_RIEGO;
            }

            return TipoRecomendacion.RIEGO_INTENSO;
        }

        // Riego ligero
        if (humedad >= 20 &&
            humedad <= 40 &&
            temperatura > 25 &&
            lluvia == PrevisionLluvia.SIN_LLUVIA) {

            if (maximaInsolacion) {
                return TipoRecomendacion.POSPONER_RIEGO;
            }

            return TipoRecomendacion.RIEGO_LIGERO;
        }

        // No se cumple ninguna regla
        return TipoRecomendacion.NO_REGAR;
    }

    public boolean esMaximaInsolacion(LocalTime hora) {

        return !hora.isBefore(LocalTime.of(12, 0)) &&
                hora.isBefore(LocalTime.of(16, 0));
    }
}