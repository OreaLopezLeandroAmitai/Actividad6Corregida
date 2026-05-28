package problemab;

import excepciones.*;
import java.util.ArrayList;

public class Fruta {

    private String nombre;
    private double extensionTerreno;
    private double costoProduccion;
    private double precioVenta;
    private double extensionMaxima;

    private ArrayList<Periodo> listaPeriodos;

    public Fruta(String nombre,
                 double extensionTerreno,
                 double costoProduccion,
                 double precioVenta,
                 double extensionMaxima)
            throws ExtensionInvalidaException,
            PrecioInvalidoException {

        if (extensionMaxima > 10) {

            throw new ExtensionInvalidaException(
                    "Extension maxima invalida");
        }

        if (extensionTerreno < 0.5 ||
                extensionTerreno > extensionMaxima) {

            throw new ExtensionInvalidaException(
                    "Extension fuera de rango");
        }

        double porcentaje =
                ((precioVenta - costoProduccion)
                        / costoProduccion) * 100;

        if (precioVenta <= costoProduccion ||
                porcentaje < 5 ||
                porcentaje > 30) {

            throw new PrecioInvalidoException(
                    "Precio invalido");
        }

        this.nombre = nombre;
        this.extensionTerreno = extensionTerreno;
        this.costoProduccion = costoProduccion;
        this.precioVenta = precioVenta;
        this.extensionMaxima = extensionMaxima;

        listaPeriodos = new ArrayList<>();
    }

    public void agregarPeriodo(Periodo p) {
        listaPeriodos.add(p);
    }

    public double calcularGanancia(Periodo p) {

        return p.getCantidadEstimada()
                * (precioVenta - costoProduccion);
    }

    @Override
    public String toString() {
        return nombre;
    }
}