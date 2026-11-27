package lab3;

/** Nivelul 1 al ramurii clatitelor: Produs -> Clatita. */
public class Clatita extends Produs {

    private final Dimensiune dimensiune;

    public Clatita(String nume, double pretBaza, int stoc, Dimensiune dimensiune) {
        super(nume, pretBaza, stoc);
        if (dimensiune == null) {
            throw new IllegalArgumentException("Dimensiunea clatitei este obligatorie.");
        }
        this.dimensiune = dimensiune;
    }

    // marimea implicita: MEDIE (pretul de baza)
    public Clatita(String nume, double pretBaza, int stoc) {
        this(nume, pretBaza, stoc, Dimensiune.MEDIE);
    }

    @Override
    public String categorie() {
        return "Clatita";
    }

    public Dimensiune getDimensiune() { return dimensiune; }

    @Override
    public double pretFinal() {
        return super.pretFinal() + dimensiune.getSupliment();
    }

    @Override
    public String toString() {
        return super.toString() + " [" + dimensiune + ", " + dimensiune.getDiametruCm() + " cm]";
    }
}
