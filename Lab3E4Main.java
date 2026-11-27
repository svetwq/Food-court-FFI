package lab3;

import java.math.BigDecimal;
import java.util.Locale;

/** Etapa 4: experimentul BigDecimal si verificarile pentru Comanda. */
public class Lab3E4Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("--- Experiment ---");
        double s = 0;
        for (int i = 0; i < 10; i++) s += 0.10;
        System.out.println(s);
        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) b = b.add(new BigDecimal("0.10"));
        System.out.println(b);
        System.out.println(new BigDecimal(0.10));   // valoarea exacta a lui double 0.10
        System.out.println(new BigDecimal("0.10"));

        System.out.println("\n--- Verificari Comanda ---");
        Bautura limonada = new Bautura("Limonada", 15.0, 5, 300, false);
        Comanda c = new Comanda();
        c.adauga(limonada, 1);
        c.adauga(limonada, 1);   // acelasi produs: se mareste cantitatea liniei
        System.out.println("Linii in comanda: " + c.getLinii().size()
                + ", cantitate: " + c.getLinii().get(0).getCantitate()
                + ", total: " + c.total() + ", stoc ramas: " + limonada.getStoc());

        int stocInainte = limonada.getStoc();
        boolean ok = c.adauga(limonada, 10);   // refuz: mesaj, fara exceptie
        System.out.println("Acceptat: " + ok + ", stoc inainte: " + stocInainte
                + ", stoc dupa: " + limonada.getStoc());
    }
}
