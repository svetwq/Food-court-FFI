package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Comanda: compune liniile (le creeaza ea si ele dispar odata cu ea). */
public class Comanda {

    // regula proprie a standului (Etapa 5)
    public static final int PRAG_CLATITE_OFERTA = 3;
    public static final String DESCRIERE_OFERTA = "Oferta 3+: cea mai ieftina clatita gratuita";

    private final List<LinieComanda> linii = new ArrayList<>();
    private boolean inchisa = false;

    /** Adauga produsul; intoarce false (cu mesaj, fara exceptie) daca nu se poate. */
    public boolean adauga(Produs p, int cantitate) {
        if (p == null || cantitate <= 0) {
            throw new IllegalArgumentException("Produs sau cantitate invalida.");
        }
        if (inchisa) {
            System.out.println("Refuzat: comanda este deja inchisa (are bon).");
            return false;
        }
        if (!p.areStoc(cantitate)) {
            System.out.println("Refuzat: " + p.getNume() + " x" + cantitate
                    + " (stoc disponibil: " + p.getStoc() + ")");
            return false;
        }
        p.scadeStoc(cantitate);
        for (LinieComanda l : linii) {
            if (l.getProdus().equals(p)) {       // equals din Etapa 2
                l.adaugaCantitate(cantitate);
                return true;
            }
        }
        linii.add(new LinieComanda(p, cantitate));
        return true;
    }

    public List<LinieComanda> getLinii() {
        return Collections.unmodifiableList(linii);
    }

    public boolean esteGoala() { return linii.isEmpty(); }

    void inchide() { inchisa = true; }

    public BigDecimal subtotalLinii() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LinieComanda l : linii) {
            suma = suma.add(l.subtotal());
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Regula proprie: daca in comanda sunt cel putin 3 clatite (suma cantitatilor),
     * cea mai ieftina clatita din comanda este gratuita.
     */
    public BigDecimal reducereOferta() {
        int nrClatite = 0;
        BigDecimal celMaiIeftina = null;
        for (LinieComanda l : linii) {
            if (l.getProdus() instanceof Clatita) {
                nrClatite += l.getCantitate();
                BigDecimal pu = l.pretUnitar();
                if (celMaiIeftina == null || pu.compareTo(celMaiIeftina) < 0) {
                    celMaiIeftina = pu;
                }
            }
        }
        if (nrClatite >= PRAG_CLATITE_OFERTA && celMaiIeftina != null) {
            return celMaiIeftina;
        }
        return BigDecimal.ZERO.setScale(2);
    }

    public BigDecimal total() {
        return subtotalLinii().subtract(reducereOferta()).setScale(2, RoundingMode.HALF_UP);
    }
}
