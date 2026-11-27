package lab3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;

/** Standul Crepe Corner FFI. Parametri personali pentru N = 4. */
public class Stand {

    public static final int N = 4;
    public static final int MIN_PRODUSE = 6 + N % 3;      // 7
    public static final int REDUCERE_COMBO = 10 + N % 6;  // 14 (%)
    public static final int K_CADOU = 3 + N % 4;          // 3
    public static final String CADOU = "mini-clatita cu dulceata, gratuita";

    private final String nume;
    private final List<Produs> catalog = new ArrayList<>();  // agregare
    private final List<Meniu> meniuri = new ArrayList<>();   // agregare
    private final List<Bon> bonuri = new ArrayList<>();      // compozitie: le creeaza standul

    public Stand(String nume) {
        this.nume = nume;
    }

    public void adaugaProdus(Produs p) { catalog.add(p); }
    public void adaugaMeniu(Meniu m) { meniuri.add(m); }

    /** Emite bonul pentru o comanda; comanda goala nu primeste bon. */
    public Bon emiteBon(Comanda comanda) {
        if (comanda == null || comanda.esteGoala()) {
            System.out.println("Comanda goala: nu se emite bon.");
            return null;
        }
        Bon bon = new Bon(comanda);
        bonuri.add(bon);
        return bon;
    }

    public String getNume() { return nume; }
    public List<Produs> getCatalog() { return Collections.unmodifiableList(catalog); }
    public List<Meniu> getMeniuri() { return Collections.unmodifiableList(meniuri); }
    public List<Bon> getBonuri() { return Collections.unmodifiableList(bonuri); }

    public int numarBonuri() { return bonuri.size(); }

    public BigDecimal incasariTotale() {
        BigDecimal suma = BigDecimal.ZERO.setScale(2);
        for (Bon b : bonuri) {
            suma = suma.add(b.getTotal());
        }
        return suma;
    }

    /** Bucati vandute pe produs, adunate din toate bonurile. */
    public Map<Produs, Integer> vanzari() {
        Map<Produs, Integer> m = new LinkedHashMap<>();
        for (Bon b : bonuri) {
            for (LinieComanda l : b.getComanda().getLinii()) {
                m.merge(l.getProdus(), l.getCantitate(), Integer::sum);
            }
        }
        return m;
    }

    public String celMaiVandut() {
        Map.Entry<Produs, Integer> best = null;
        for (Map.Entry<Produs, Integer> e : vanzari().entrySet()) {
            if (best == null || e.getValue() > best.getValue()) {
                best = e;
            }
        }
        return best == null ? "-" : best.getKey().getNume() + " (" + best.getValue() + " buc.)";
    }
}
