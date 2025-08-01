
public class NoteInvalideException extends Exception {

    public NoteInvalideException() {
        super("La note doit être comprise entre 0 et 20");
    }

    public NoteInvalideException(String message) {
        super(message);
    }

    public NoteInvalideException(String message, Throwable cause) {
        super(message, cause);
    }
}
