package lab3;

import java.util.Locale;

public class Lab3Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Produs p1 = new Produs("Clatita Nutella-banana", 30.0, 20);
        Produs p2 = new Produs("Limonada", 15.0);
        System.out.println(p1);
        System.out.println(p2);

        try {
            new Produs("", 10, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("OK, exceptie (denumire): " + e.getMessage());
        }
        try {
            new Produs("Cafea latte", -12.5, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("OK, exceptie (pret): " + e.getMessage());
        }

        Produs p3 = new Produs("Cafea latte", 18.0, 10);
        System.out.println(p3);
        System.out.println("Id-ul celui de-al treilea produs: " + p3.getId()); // 3

        Produs dublura = new Produs("limonada", 99.0);
        System.out.println("p2.equals(dublura): " + p2.equals(dublura)); // true
        System.out.println("p2.equals(p3): " + p2.equals(p3));           // false
    }
}
