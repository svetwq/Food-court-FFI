package lab3;

/** Nivelul 2: Produs -> Clatita -> ClatitaDulce. */
public class ClatitaDulce extends Clatita {

    public static final double SUPLIMENT_SIROP = 2.00;

    private final String sirop; // sirul gol inseamna "fara sirop"

    public ClatitaDulce(String nume, double pretBaza, int stoc, Dimensiune dimensiune, String sirop) {
        super(nume, pretBaza, stoc, dimensiune);
        this.sirop = (sirop == null) ? "" : sirop.trim();
    }

    @Override
    public String categorie() {
        return "Clatita dulce";
    }

    public String getSirop() { return sirop; }

    @Override
    public double pretFinal() {
        double pret = super.pretFinal();
        return sirop.isEmpty() ? pret : pret + SUPLIMENT_SIROP;
    }

    @Override
    public String toString() {
        return super.toString() + " [sirop: " + (sirop.isEmpty() ? "fara" : sirop) + "]";
    }
}
