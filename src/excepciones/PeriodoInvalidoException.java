package excepciones;

public class PeriodoInvalidoException extends Exception {
    public PeriodoInvalidoException(String mensaje) {
        super(mensaje);
    }
}