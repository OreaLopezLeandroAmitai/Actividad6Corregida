package problemaa;

import excepciones.*;

public class Prenda {

    private String modelo;
    private String tela;
    private double costoProduccion;
    private String genero;
    private String temporada;
    private double costoMaximo;

    public Prenda(String modelo, String tela,
                  double costoProduccion,
                  String genero,
                  String temporada,
                  double costoMaximo)
            throws GeneroInvalidoException,
            TemporadaInvalidaException,
            CostoExcedidoException {

        this.modelo = modelo;
        this.tela = tela;
        this.costoMaximo = costoMaximo;

        validarGenero(genero);
        validarTemporada(temporada);
        validarCosto(costoProduccion);

        this.genero = genero;
        this.temporada = temporada;
        this.costoProduccion = costoProduccion;
    }

    private void validarGenero(String genero)
            throws GeneroInvalidoException {

        if (!genero.equalsIgnoreCase("masculino") &&
                !genero.equalsIgnoreCase("femenino") &&
                !genero.equalsIgnoreCase("mixto")) {

            throw new GeneroInvalidoException(
                    "Genero invalido");
        }
    }

    private void validarTemporada(String temporada)
            throws TemporadaInvalidaException {

        if (!temporada.equalsIgnoreCase("primavera") &&
                !temporada.equalsIgnoreCase("verano") &&
                !temporada.equalsIgnoreCase("otoño") &&
                !temporada.equalsIgnoreCase("invierno")) {

            throw new TemporadaInvalidaException(
                    "Temporada invalida");
        }
    }

    private void validarCosto(double costo)
            throws CostoExcedidoException {

        if (costo > costoMaximo) {
            throw new CostoExcedidoException(
                    "Costo excedido");
        }
    }

    public double getCostoProduccion() {
        return costoProduccion;
    }

    @Override
    public String toString() {
        return modelo + " - " + genero;
    }
}