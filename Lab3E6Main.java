package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/** Etapa 6: agregarea (meniuri) si meniul combo. */
public class Lab3E6Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // produsele se creeaza in afara meniurilor
        Bautura cafea = new Bautura("Cafea latte", 18.0, 10, 300, true);
        ClatitaDulce nutella = new ClatitaDulce("Nutella-banana", 30.0, 20, Dimensiune.MEDIE, "");
        ClatitaSarata sunca = new ClatitaSarata("Sunca-cascaval", 28.0, 25, Dimensiune.MEDIE, false);

        Meniu meniuDimineata = new Meniu("Meniul diminetii");
        Meniu meniuZilei = new Meniu("Meniul zilei");
        meniuDimineata.adaugaProdus(cafea);
        meniuDimineata.adaugaProdus(nutella);
        meniuZilei.adaugaProdus(cafea);
        meniuZilei.adaugaProdus(sunca);

        System.out.println("--- 6.1 Agregarea ---");
        System.out.println(meniuDimineata);
        System.out.println(meniuZilei);
        System.out.println("(1) Acelasi obiect in ambele meniuri: "
                + (meniuDimineata.getProduse().get(0) == meniuZilei.getProduse().get(0)));

        cafea.setPretBaza(20.0);
        System.out.println("(2) Dupa setPretBaza(20.0):");
        System.out.println(meniuDimineata);
        System.out.println(meniuZilei);

        meniuDimineata = null;
        System.out.println("(3) meniuDimineata = null; produsul exista: " + cafea.getNume());
        Comanda c = new Comanda();
        boolean ok = c.adauga(cafea, 1);
        System.out.println("    Comandat dupa stergerea meniului: " + ok + ", stoc: " + cafea.getStoc());
        System.out.println("    Mai este in meniul zilei: " + meniuZilei.getProduse().contains(cafea));

        System.out.println("\n--- 6.2 Meniul combo ---");
        ClatitaDulce branza = new ClatitaDulce("Branza dulce cu stafide", 26.0, 15, Dimensiune.MEDIE, "miere");
        Bautura limonada = new Bautura("Limonada", 15.0, 1, 300, false); // stoc 1, ca sa se epuizeze
        MeniuCombo combo = new MeniuCombo("Combo dulce", branza, limonada);
        System.out.println(combo);

        BigDecimal factor = BigDecimal.valueOf(100 - Stand.REDUCERE_COMBO).movePointLeft(2);
        BigDecimal manual = BigDecimal.valueOf(branza.pretFinal())
                .add(BigDecimal.valueOf(limonada.pretFinal()))
                .multiply(factor).setScale(2, RoundingMode.HALF_UP);
        System.out.println("Calcul manual: (" + branza.pretFinal() + " + " + limonada.pretFinal()
                + ") x " + factor + " = " + manual + " | afisat: " + combo.pretFinal());

        Comanda c1 = new Comanda();
        System.out.println("Combo 1 acceptat: " + c1.adauga(combo, 1));
        System.out.println("Stoc limonada acum: " + limonada.getStoc() + ", stoc combo: " + combo.getStoc());
        Comanda c2 = new Comanda();
        System.out.println("Combo 2 acceptat: " + c2.adauga(combo, 1));   // refuz: limonada epuizata
    }
}
