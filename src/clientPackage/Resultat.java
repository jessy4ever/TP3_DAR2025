package clientPackage;
import java.io.Serializable;

public class Resultat implements Serializable {
    private static final long serialVersionUID = 1L;
    private double valeur;
    private String message;

    public Resultat(double valeur, String message) {
        this.valeur = valeur;
        this.message = message;
    }

    public double getValeur() { return valeur; }
    public String getMessage() { return message; }
}
