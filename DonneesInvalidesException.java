
public class DonneesInvalidesException extends Exception {

    public DonneesInvalidesException() {
        super("Données invalides fournies");
    }

    public DonneesInvalidesException(String message) {
        super(message);
    }

    public DonneesInvalidesException(String message, Throwable cause) {
        super(message, cause);
    }
}
