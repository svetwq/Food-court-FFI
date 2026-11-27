package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** O linie a comenzii. Se creeaza doar in interiorul clasei Comanda. */
public class LinieComanda {

    private final Produs produs;
    private int cantitate;

    // constructor NEpublic (vizibil doar in pachetul lab3, practic doar pentru Comanda)
    LinieComanda(Produs produs, int cantitate) {
        if (produs == null || cantitate <= 0) {
            throw new IllegalArgumentException("Linie invalida.");
        }
        this.produs = produs;
        this.cantitate = cantitate;
    }

    void adaugaCantitate(int extra) {
        cantitate += extra;
    }

    public Produs getProdus() { return produs; }
    public int getCantitate() { return cantitate; }

    public BigDecimal pretUnitar() {
        return BigDecimal.valueOf(produs.pretFinal()).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal subtotal() {
        return pretUnitar().multiply(BigDecimal.valueOf(cantitate)).setScale(2, RoundingMode.HALF_UP);
    }
}
