package entities.esercizio1;

public class Rettangolo {

    // Attributi
    private double altezza;
    private double larghezza;


    // Costruttore
    public Rettangolo(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    // Metodi Stampe
    public static void stampaRettangolo(Rettangolo rettangolo) {
        System.out.println("***Dati Rettangolo***");
        System.out.println("Area:" + " " + rettangolo.calcolaArea());
        System.out.println("Perimetro:" + " " + rettangolo.calcolaPerimetro());
    }

    public static void stampaRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("***Dati Rettangoli***");
        System.out.println("Primo rettangolo" + " " + "Area:" + " " + r1.calcolaArea() + " " + "Perimetro:" + r1.calcolaPerimetro());
        System.out.println("Secondo rettangolo" + " " + "Area:" + " " + r2.calcolaArea() + " " + "Perimetro:" + r2.calcolaPerimetro());
        System.out.println("Somma Area:" + " " + (r1.calcolaArea() + r2.calcolaArea()));
        System.out.println("Somma Perimetro:" + " " + (r1.calcolaPerimetro() + r2.calcolaPerimetro()));
    }

    // Metodo calcola perimetro
    public double calcolaPerimetro() {
        return 2 * (altezza + larghezza);
    }

    // Metodo calcola area
    public double calcolaArea() {
        return altezza * larghezza;
    }

    // Metodi Getter e Setter
    public double getAltezza() {
        return altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public double getLarghezza() {
        return larghezza;
    }

    public void setLarghezza(double larghezza) {
        this.larghezza = larghezza;
    }
}
