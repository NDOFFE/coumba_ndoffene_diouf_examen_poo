
public class AccesRefuseException extends Exception {

    public AccesRefuseException() {
        super("Accès refusé : droits insuffisants");
    }

    public AccesRefuseException(String message) {
        super(message);
    }

    public AccesRefuseException(String message, Throwable cause) {
        super(message, cause);
    }
}
