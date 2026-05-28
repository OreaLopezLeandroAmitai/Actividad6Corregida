package problemaa;

import excepciones.*;
import java.time.LocalDate;

public class Lote {

    private int numeroLote;
    private int numeroPiezas;
    private LocalDate fechaFabricacion;
    private Prenda prenda;

    public Lote(int numeroLote,
                int numeroPiezas,
                LocalDate fechaFabricacion,
                Prenda prenda)
            throws NumeroPiezasInvalidoException {

        this.numeroLote = numeroLote;

        if (numeroPiezas < 50 ||
                numeroPiezas > 350) {

            throw new NumeroPiezasInvalidoException(
                    "Numero de piezas invalido");
        }

        this.numeroPiezas = numeroPiezas;
        this.fechaFabricacion = fechaFabricacion;
        this.prenda = prenda;
    }

    public double calcularCostoProduccion() {
        return prenda.getCostoProduccion()
                * numeroPiezas;
    }

    public double calcularPrecioVentaPieza() {
        return prenda.getCostoProduccion() * 1.15;
    }

    public double calcularPrecioVentaLote() {
        return calcularPrecioVentaPieza()
                * numeroPiezas * 1.05;
    }

    @Override
    public String toString() {
        return "Lote " + numeroLote;
    }
}