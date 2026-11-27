package lab3;

import java.util.Objects;

/**
 * Superclasa ierarhiei de produse a standului Crepe Corner FFI.
 * Etapa 2, extinsa in etapele 4 si 6 (stoc, setter de pret).
 */
public class Produs {

    // contor comun tuturor produselor: primul produs creat primeste id 1
    private static int contor = 0;

    private final int id;
    private String nume;
    private double pretBaza;
    private int stoc;

    // constructor "complet": validarea se face prin metodele statice de mai jos
    public Produs(String nume, double pretBaza, int stoc) {
        if (nume == null || nume.isBlank()) {
            throw new IllegalArgumentException("Denumirea produsului nu poate fi goala.");
        }
        valideazaPret(pretBaza);
        if (stoc < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ: " + stoc);
        }
        // id-ul se atribuie DUPA validare: un produs invalid nu consuma id
        this.id = ++contor;
        this.nume = nume.trim();
        this.pretBaza = pretBaza;
        this.stoc = stoc;
    }

    // constructor scurt: stoc implicit 0, delega prin this(...)
    public Produs(String nume, double pretBaza) {
        this(nume, pretBaza, 0);
    }

    private static void valideazaPret(double pret) {
        if (Double.isNaN(pret) || pret < 0) {
            throw new IllegalArgumentException("Pretul de baza nu poate fi negativ: " + pret);
        }
    }

    public double pretFinal() {
        return pretBaza;
    }

    /** Categoria logica a produsului; subclasele o suprascriu. */
    public String categorie() {
        return "Produs";
    }

    public int getId() { return id; }
    public String getNume() { return nume; }
    public double getPretBaza() { return pretBaza; }
    public int getStoc() { return stoc; }

    public void setPretBaza(double pretBaza) {
        valideazaPret(pretBaza);
        this.pretBaza = pretBaza;
    }

    // verifica daca se poate vinde cantitatea ceruta (suprascrisa in MeniuCombo)
    public boolean areStoc(int cantitate) {
        return cantitate > 0 && getStoc() >= cantitate;
    }

    // scade stocul; refuza (exceptie) daca stocul nu ajunge
    public void scadeStoc(int cantitate) {
        if (!areStoc(cantitate)) {
            throw new IllegalArgumentException("Stoc insuficient pentru " + nume);
        }
        stoc -= cantitate;
    }

    public static int getContor() { return contor; }

    @Override
    public String toString() {
        return String.format("Produs #%d: %s, categorie %s, baza %.2f lei, final %.2f lei, stoc %d",
                id, getNume(), categorie(), getPretBaza(), pretFinal(), getStoc());
    }

    // egalitate dupa denumire (fara diferenta de majuscule) si dupa clasa exacta
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produs altul = (Produs) o;
        return nume.equalsIgnoreCase(altul.nume);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nume.toLowerCase());
    }
}
