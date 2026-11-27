package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Combo = este un Produs (mostenire) si are produse (agregare).
 * Nu are stoc propriu: stocul este cel al celei mai putin aprovizionate componente.
 */
public class MeniuCombo extends Produs {

    private final List<Produs> componente;

    public MeniuCombo(String nume, Produs... componente) {
        super(nume, 0.0, 0);
        if (componente == null || componente.length < 2) {
            throw new IllegalArgumentException("Un combo are cel putin doua componente.");
        }
        List<Produs> lista = new ArrayList<>();
        for (Produs p : componente) {
            if (p == null || lista.contains(p)) {
                throw new IllegalArgumentException("Componenta nula sau repetata.");
            }
            lista.add(p);
        }
        this.componente = lista;
    }

    @Override
    public String categorie() {
        return "Combo";
    }

    public List<Produs> getComponente() {
        return Collections.unmodifiableList(componente);
    }

    private BigDecimal sumaComponente() {
        BigDecimal suma = BigDecimal.ZERO;
        for (Produs p : componente) {
            suma = suma.add(BigDecimal.valueOf(p.pretFinal()));
        }
        return suma;
    }

    // "pretul de baza" al combo-ului = suma preturilor finale ale componentelor
    @Override
    public double getPretBaza() {
        return sumaComponente().doubleValue();
    }

    @Override
    public void setPretBaza(double pret) {
        throw new UnsupportedOperationException("Pretul combo-ului rezulta din componente.");
    }

    @Override
    public double pretFinal() {
        BigDecimal factor = BigDecimal.valueOf(100 - Stand.REDUCERE_COMBO).movePointLeft(2);
        return sumaComponente().multiply(factor).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    @Override
    public int getStoc() {
        int min = Integer.MAX_VALUE;
        for (Produs p : componente) {
            min = Math.min(min, p.getStoc());
        }
        return min;
    }

    @Override
    public void scadeStoc(int cantitate) {
        if (!areStoc(cantitate)) {
            throw new IllegalArgumentException("Combo indisponibil: " + getNume());
        }
        for (Produs p : componente) {
            p.scadeStoc(cantitate);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString()).append(" [combo: ");
        for (int i = 0; i < componente.size(); i++) {
            sb.append(i > 0 ? " + " : "").append(componente.get(i).getNume());
        }
        return sb.append(", -").append(Stand.REDUCERE_COMBO).append("%]").toString();
    }
}
