package problemac;

import excepciones.*;

public class CuerpoCeleste {

    private String nombre;
    private double latitud;
    private double longitud;
    private int periodo;
    private double distancia;
    private String composicion;

    public CuerpoCeleste(String nombre,
                         double latitud,
                         double longitud,
                         int periodo,
                         double distancia,
                         String composicion)
            throws CoordenadaInvalidaException,
            MesInvalidoException {

        if (latitud > 180 || latitud < -180 ||
                longitud > 180 || longitud < -180) {

            throw new CoordenadaInvalidaException(
                    "Coordenadas invalidas");
        }

        if (periodo < 1 ||
                periodo > 12) {

            throw new MesInvalidoException(
                    "Mes invalido");
        }

        this.nombre = nombre;
        this.latitud = latitud;
        this.longitud = longitud;
        this.periodo = periodo;
        this.distancia = distancia;
        this.composicion = composicion;
    }

    public double calcularDesplazamiento(
            CuerpoCeleste otro) {

        double lat =
                this.latitud - otro.latitud;

        double lon =
                this.longitud - otro.longitud;

        return Math.sqrt(
                Math.pow(lat, 2)
                        + Math.pow(lon, 2));
    }

    @Override
    public String toString() {
        return nombre;
    }
}