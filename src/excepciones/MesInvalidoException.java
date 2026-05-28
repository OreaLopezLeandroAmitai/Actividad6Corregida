package excepciones;

public class MesInvalidoException extends Exception {
    public MesInvalidoException(String mensaje) {
        super(mensaje);
    }
}