
public class CoursCompletException extends Exception {

    public CoursCompletException() {
        super("Le cours est complet (30 étudiants maximum)");
    }

    public CoursCompletException(String message) {
        super(message);
    }

    public CoursCompletException(String message, Throwable cause) {
        super(message, cause);
    }
}
System.out.println("Date de l'évaluation: " + eval.getDateEvaluation());
    }
}
