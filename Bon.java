package lab3;

import java.math.BigDecimal;

/** Bonul refera comanda (agregare) si pastreaza valorile calculate la emitere. */
public class Bon {

    private static int contorBonuri = 0;

    private final int numar;
    private final Comanda comanda;
    private final BigDecimal subtotal;
    private final BigDecimal reducere;
    private final BigDecimal total;
    private final String cadou; // null daca bonul nu are cadou

    // creat doar de Stand.emiteBon(...)
    Bon(Comanda comanda) {
        if (comanda == null || comanda.esteGoala()) {
            throw new IllegalArgumentException("Bonul necesita o comanda cu cel putin o linie.");
        }
        comanda.inchide(); // dupa bon, comanda nu mai poate fi modificata
        this.numar = ++contorBonuri;
        this.comanda = comanda;
        this.subtotal = comanda.subtotalLinii();
        this.reducere = comanda.reducereOferta();
        this.total = comanda.total();
        this.cadou = (numar % Stand.K_CADOU == 0) ? Stand.CADOU : null;
    }

    public int getNumar() { return numar; }
    public Comanda getComanda() { return comanda; }
    public BigDecimal getTotal() { return total; }
    public String getCadou() { return cadou; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("===== BON nr. %d =====%n", numar));
        for (LinieComanda l : comanda.getLinii()) {
            sb.append(String.format("  %-26s %2d x %7s = %8s%n", l.getProdus().getNume(),
                    l.getCantitate(), l.pretUnitar().toPlainString(), l.subtotal().toPlainString()));
        }
        sb.append(String.format("  Subtotal: %s lei%n", subtotal.toPlainString()));
        if (reducere.signum() > 0) {
            sb.append(String.format("  Reducere (%s): -%s lei%n", Comanda.DESCRIERE_OFERTA, reducere.toPlainString()));
        }
        sb.append(String.format("  TOTAL: %s lei%n", total.toPlainString()));
        if (cadou != null) {
            sb.append("  CADOU: ").append(cadou).append("\n");
        }
        return sb.toString();
    }
}
