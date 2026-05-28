package problemab;

import excepciones.*;

public class Periodo {

    private int numeroPeriodo;
    private double cantidadEstimada;

    public Periodo(int numeroPeriodo,
                   double cantidadEstimada)
            throws PeriodoInvalidoException,
            ProduccionInvalidaException {

        if (numeroPeriodo < 1 ||
                numeroPeriodo > 6) {

            throw new PeriodoInvalidoException(
                    "Periodo invalido");
        }

        if (cantidadEstimada < 0.5 ||
                cantidadEstimada > 200) {

            throw new ProduccionInvalidaException(
                    "Cantidad invalida");
        }

        this.numeroPeriodo = numeroPeriodo;
        this.cantidadEstimada = cantidadEstimada;
    }

    public double getCantidadEstimada() {
        return cantidadEstimada;
    }
}