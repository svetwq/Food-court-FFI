package lab3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Meniu = agregare: produsele sunt create in afara lui si exista independent. */
public class Meniu {

    private final String denumire;
    private final List<Produs> produse = new ArrayList<>();

    public Meniu(String denumire) {
        if (denumire == null || denumire.isBlank()) {
            throw new IllegalArgumentException("Denumirea meniului nu poate fi goala.");
        }
        this.denumire = denumire.trim();
    }

    public void adaugaProdus(Produs p) {
        if (p == null) {
            throw new IllegalArgumentException("Produs null.");
        }
        if (!produse.contains(p)) {
            produse.add(p);
        }
    }

    public String getDenumire() { return denumire; }

    public List<Produs> getProduse() {
        return Collections.unmodifiableList(produse);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(denumire).append(":\n");
        for (Produs p : produse) {
            sb.append(String.format("   - %s (%.2f lei)%n", p.getNume(), p.pretFinal()));
        }
        return sb.toString();
    }
}
