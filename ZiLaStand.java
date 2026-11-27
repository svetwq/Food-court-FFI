package lab3;

import java.util.Locale;
import java.util.Map;

/** Etapa 7: o zi la stand (scenariu fix). */
public class ZiLaStand {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Stand stand = new Stand("Crepe Corner FFI");

        ClatitaDulce nutella = new ClatitaDulce("Nutella-banana", 30.0, 20, Dimensiune.MARE, "ciocolata");
        ClatitaDulce dulceata = new ClatitaDulce("Dulceata de visine", 24.0, 20, Dimensiune.MICA, "");
        ClatitaDulce branza = new ClatitaDulce("Branza dulce cu stafide", 26.0, 15, Dimensiune.MEDIE, "miere");
        ClatitaSarata sunca = new ClatitaSarata("Sunca-cascaval", 28.0, 25, Dimensiune.MEDIE, false);
        ClatitaSarata spanac = new ClatitaSarata("Spanac-feta", 27.0, 15, Dimensiune.MARE, false);
        ClatitaSarata pui = new ClatitaSarata("Pui-ciuperci", 32.0, 15, Dimensiune.MEDIE, true);
        Bautura limonada = new Bautura("Limonada", 15.0, 30, 400, false);
        Bautura cafea = new Bautura("Cafea latte", 18.0, 3, 300, true);   // stoc mic, intentionat
        Gustare gogosi = new Gustare("Mini-gogosi", 40.0, 10, 150);
        MeniuCombo comboDulce = new MeniuCombo("Combo dulce", branza, cafea);

        Produs[] produse = {nutella, dulceata, branza, sunca, spanac, pui, limonada, cafea, gogosi, comboDulce};
        for (Produs p : produse) {
            stand.adaugaProdus(p);
        }

        Meniu dimineata = new Meniu("Meniul diminetii");
        dimineata.adaugaProdus(cafea);
        dimineata.adaugaProdus(gogosi);
        Meniu zilei = new Meniu("Meniul zilei");
        zilei.adaugaProdus(sunca);
        zilei.adaugaProdus(spanac);
        zilei.adaugaProdus(limonada);
        stand.adaugaMeniu(dimineata);
        stand.adaugaMeniu(zilei);

        System.out.println("=== " + stand.getNume() + ": deschidere ===");
        System.out.println("Parametri N=" + Stand.N + ": minim " + Stand.MIN_PRODUSE + " produse, combo -"
                + Stand.REDUCERE_COMBO + "%, cadou la fiecare al " + Stand.K_CADOU + "-lea bon");
        for (Produs p : stand.getCatalog()) {
            System.out.println(p);
        }
        for (Meniu m : stand.getMeniuri()) {
            System.out.println(m);
        }

        System.out.println(">>> Comanda 1 (acelasi produs de doua ori)");
        Comanda c1 = new Comanda();
        c1.adauga(nutella, 1);
        c1.adauga(limonada, 1);
        c1.adauga(limonada, 1);
        System.out.println(stand.emiteBon(c1));

        System.out.println(">>> Comanda 2 (meniu combo)");
        Comanda c2 = new Comanda();
        c2.adauga(comboDulce, 1);
        System.out.println(stand.emiteBon(c2));

        System.out.println(">>> Comanda 3 (regula proprie activa; bonul k cu cadou)");
        Comanda c3 = new Comanda();
        c3.adauga(dulceata, 1);
        c3.adauga(sunca, 1);
        c3.adauga(spanac, 1);
        System.out.println(stand.emiteBon(c3));

        System.out.println(">>> Comanda 4 (refuzata partial din cauza stocului)");
        Comanda c4 = new Comanda();
        c4.adauga(gogosi, 6);
        c4.adauga(gogosi, 6);
        c4.adauga(limonada, 1);
        System.out.println(stand.emiteBon(c4));

        System.out.println(">>> Comanda 5 (epuizeaza cafeaua)");
        Comanda c5 = new Comanda();
        c5.adauga(cafea, 2);
        c5.adauga(pui, 1);
        System.out.println(stand.emiteBon(c5));

        System.out.println(">>> Comanda 6 (combo refuzat: cafea epuizata; regula neactivata)");
        Comanda c6 = new Comanda();
        c6.adauga(comboDulce, 1);
        c6.adauga(sunca, 2);
        System.out.println(stand.emiteBon(c6));

        System.out.println("=== Inchiderea zilei ===");
        System.out.println("Numar de bonuri: " + stand.numarBonuri());
        System.out.println("Incasari totale: " + stand.incasariTotale() + " lei");
        System.out.println("Cel mai vandut produs: " + stand.celMaiVandut());
        System.out.println("Vanzari pe produs:");
        for (Map.Entry<Produs, Integer> e : stand.vanzari().entrySet()) {
            System.out.println("  " + e.getKey().getNume() + ": " + e.getValue() + " buc.");
        }
        System.out.println("Stoc ramas:");
        for (Produs p : stand.getCatalog()) {
            System.out.println("  " + p.getNume() + ": " + p.getStoc());
        }
    }
}
