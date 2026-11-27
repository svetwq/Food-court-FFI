package lab3;

import java.util.Locale;

public class Lab3E3Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Produs[] meniu = {
            new ClatitaDulce("Nutella-banana", 30.0, 20, Dimensiune.MARE, "ciocolata"),
            new ClatitaDulce("Dulceata de visine", 24.0, 20, Dimensiune.MICA, ""),
            new ClatitaDulce("Branza dulce cu stafide", 26.0, 15, Dimensiune.MEDIE, "miere"),
            new ClatitaSarata("Sunca-cascaval", 28.0, 25, Dimensiune.MEDIE, false),
            new ClatitaSarata("Spanac-feta", 27.0, 15, Dimensiune.MARE, false),
            new ClatitaSarata("Pui-ciuperci", 32.0, 15, Dimensiune.MEDIE, true),
            new Bautura("Limonada", 15.0, 30, 400, false),
            new Bautura("Cafea latte", 18.0, 30, 300, true),
            new Gustare("Mini-gogosi", 40.0, 10, 150)
        };

        for (Produs p : meniu) {
            System.out.println(p);
        }
    }
}
