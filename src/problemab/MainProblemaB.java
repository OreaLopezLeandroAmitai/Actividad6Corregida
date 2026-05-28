package problemab;

public class MainProblemaB {

    public static void main(String[] args) {

        try {

            EmpresaAgricola empresa =
                    new EmpresaAgricola();

            Fruta fruta1 = new Fruta(
                    "Manzana",
                    5,
                    1000,
                    1200,
                    10
            );

            Fruta fruta2 = new Fruta(
                    "Naranja",
                    4,
                    900,
                    1100,
                    8
            );

            Periodo periodo1 =
                    new Periodo(1, 50);

            Periodo periodo2 =
                    new Periodo(2, 80);

            fruta1.agregarPeriodo(periodo1);
            fruta2.agregarPeriodo(periodo2);

            empresa.agregarFruta(fruta1);
            empresa.agregarFruta(fruta2);

            System.out.println("=== FRUTAS ===");
            empresa.mostrarFrutas();

            System.out.println("\nGanancia Manzana: "
                    + fruta1.calcularGanancia(periodo1));

            System.out.println("Ganancia Naranja: "
                    + fruta2.calcularGanancia(periodo2));

        } catch (Exception e) {

            System.out.println("Error: "
                    + e.getMessage());
        }
    }
}