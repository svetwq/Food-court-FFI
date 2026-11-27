package lab3;

/** Nivelul 2: Produs -> Clatita -> ClatitaSarata. */
public class ClatitaSarata extends Clatita {

    public static final double SUPLIMENT_PICANT = 1.50;

    private final boolean picanta;

    public ClatitaSarata(String nume, double pretBaza, int stoc, Dimensiune dimensiune, boolean picanta) {
        super(nume, pretBaza, stoc, dimensiune);
        this.picanta = picanta;
    }

    @Override
    public String categorie() {
        return "Clatita sarata";
    }

    public boolean isPicanta() { return picanta; }

    @Override
    public double pretFinal() {
        double pret = super.pretFinal();
        return picanta ? pret + SUPLIMENT_PICANT : pret;
    }

    @Override
    public String toString() {
        return super.toString() + (picanta ? " [picanta]" : " [nepicanta]");
    }
}
