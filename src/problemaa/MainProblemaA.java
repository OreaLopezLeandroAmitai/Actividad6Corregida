package problemaa;

import java.time.LocalDate;

public class MainProblemaA {

    public static void main(String[] args) {

        try {

            Empresa empresa = new Empresa();

            Prenda prenda1 = new Prenda(
                    "Camisa Polo",
                    "Algodon",
                    250,
                    "Masculino",
                    "Verano",
                    500
            );

            Prenda prenda2 = new Prenda(
                    "Blusa",
                    "Seda",
                    300,
                    "Femenino",
                    "Primavera",
                    600
            );

            Lote lote1 = new Lote(
                    101,
                    100,
                    LocalDate.now(),
                    prenda1
            );

            Lote lote2 = new Lote(
                    102,
                    150,
                    LocalDate.now(),
                    prenda2
            );

            empresa.agregarPrenda(prenda1);
            empresa.agregarPrenda(prenda2);

            empresa.agregarLote(lote1);
            empresa.agregarLote(lote2);

            System.out.println("=== PRENDAS ===");
            empresa.mostrarPrendas();

            System.out.println("\n=== LOTES ===");
            empresa.mostrarLotes();

            System.out.println("\nCosto lote 1: "
                    + lote1.calcularCostoProduccion());

            System.out.println("Precio venta pieza: "
                    + lote1.calcularPrecioVentaPieza());

            System.out.println("Precio venta lote: "
                    + lote1.calcularPrecioVentaLote());

        } catch (Exception e) {

            System.out.println("Error: "
                    + e.getMessage());
        }
    }
}