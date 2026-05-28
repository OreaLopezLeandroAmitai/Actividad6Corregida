package excepciones;

public class NumeroPiezasInvalidoException extends Exception {
    public NumeroPiezasInvalidoException(String mensaje) {
        super(mensaje);
    }
}