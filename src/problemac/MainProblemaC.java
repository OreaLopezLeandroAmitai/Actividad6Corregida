package problemac;

public class MainProblemaC {

    public static void main(String[] args) {

        try {

            Observatorio observatorio =
                    new Observatorio();

            CuerpoCeleste cuerpo1 =
                    new CuerpoCeleste(
                            "Andromeda",
                            120,
                            90,
                            5,
                            5000,
                            "Gases"
                    );

            CuerpoCeleste cuerpo2 =
                    new CuerpoCeleste(
                            "Andromeda",
                            130,
                            100,
                            6,
                            5000,
                            "Gases"
                    );

            CuerpoCeleste cuerpo3 =
                    new CuerpoCeleste(
                            "Nebulosa",
                            80,
                            70,
                            3,
                            3000,
                            "Solidos"
                    );

            observatorio.agregarCuerpo(cuerpo1);
            observatorio.agregarCuerpo(cuerpo2);
            observatorio.agregarCuerpo(cuerpo3);

            System.out.println("=== CUERPOS CELESTES ===");
            observatorio.mostrarCuerpos();

            System.out.println("\nDesplazamiento:");
            System.out.println(
                    cuerpo1.calcularDesplazamiento(cuerpo2)
            );

        } catch (Exception e) {

            System.out.println("Error: "
                    + e.getMessage());
        }
    }
}