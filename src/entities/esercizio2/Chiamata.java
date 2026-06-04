package entities.esercizio2;

public class Chiamata {

    // Attributi
    private int durataMinuti;
    private String numeroChiamato;

    //Costruttore
    public Chiamata(int durataMinuti, String numeroChiamato) {
        this.durataMinuti = durataMinuti;
        this.numeroChiamato = numeroChiamato;
    }

    // Metodo Getter
    public int getDurataMinuti() {
        return durataMinuti;
    }

    public String getNumeroChiamato() {
        return numeroChiamato;
    }
}
