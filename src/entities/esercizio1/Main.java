package entities.esercizio1;

import static entities.esercizio1.Rettangolo.stampaRettangoli;
import static entities.esercizio1.Rettangolo.stampaRettangolo;

public class Main {
    public static void main(String[] args) {
        System.out.println("*****Esercizio Rettangolo*****");

        Rettangolo r1 = new Rettangolo(7.0, 14.0);
        stampaRettangolo(r1);
        Rettangolo r2 = new Rettangolo(3.0, 6.0);
        stampaRettangolo(r2);

        stampaRettangoli(r1, r2);
    }

}
