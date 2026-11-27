package lab3;

/** Subclasa directa a lui Produs. Pretul de baza este pretul pentru 100 g. */
public class Gustare extends Produs {

    private final int greutateG;

    public Gustare(String nume, double pretBaza100g, int stoc, int greutateG) {
        super(nume, pretBaza100g, stoc);
        if (greutateG <= 0) {
            throw new IllegalArgumentException("Greutatea trebuie sa fie pozitiva: " + greutateG);
        }
        this.greutateG = greutateG;
    }

    @Override
    public String categorie() {
        return "Gustare";
    }

    public int getGreutateG() { return greutateG; }

    @Override
    public double pretFinal() {
        return super.pretFinal() * greutateG / 100.0;
    }

    @Override
    public String toString() {
        return super.toString() + " [" + greutateG + " g, pret/100g]";
    }
}
