package excepciones;

public class ProduccionInvalidaException extends Exception {
    public ProduccionInvalidaException(String mensaje) {
        super(mensaje);
    }
}