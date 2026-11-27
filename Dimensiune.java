package lab3;

/** Marimea unei clatite. Pretul de baza al produsului corespunde marimii MEDIE. */
public enum Dimensiune {
    MICA(18, -3.00),
    MEDIE(24, 0.00),
    MARE(30, 5.00);

    private final int diametruCm;
    private final double supliment; // lei, adaugat la pretul de baza

    Dimensiune(int diametruCm, double supliment) {
        this.diametruCm = diametruCm;
        this.supliment = supliment;
    }

    public int getDiametruCm() { return diametruCm; }
    public double getSupliment() { return supliment; }
}
