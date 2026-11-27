package lab3;

/** Subclasa directa a lui Produs. Pretul de baza corespunde unei portii de 300 ml. */
public class Bautura extends Produs {

    public static final int VOLUM_BAZA_ML = 300;
    public static final double SUPLIMENT_100ML = 2.50;
    public static final double SUPLIMENT_LAPTE_VEGETAL = 3.00;

    private final int volumMl;
    private final boolean laptVegetal;

    public Bautura(String nume, double pretBaza, int stoc, int volumMl, boolean laptVegetal) {
        super(nume, pretBaza, stoc);
        if (volumMl <= 0) {
            throw new IllegalArgumentException("Volumul trebuie sa fie pozitiv: " + volumMl);
        }
        this.volumMl = volumMl;
        this.laptVegetal = laptVegetal;
    }

    @Override
    public String categorie() {
        return "Bautura";
    }

    public int getVolumMl() { return volumMl; }
    public boolean isLaptVegetal() { return laptVegetal; }

    @Override
    public double pretFinal() {
        double pret = super.pretFinal();
        if (volumMl > VOLUM_BAZA_ML) {
            pret += (volumMl - VOLUM_BAZA_ML) / 100.0 * SUPLIMENT_100ML;
        }
        if (laptVegetal) {
            pret += SUPLIMENT_LAPTE_VEGETAL;
        }
        return pret;
    }

    @Override
    public String toString() {
        return super.toString() + " [" + volumMl + " ml" + (laptVegetal ? ", lapte vegetal" : "") + "]";
    }
}
