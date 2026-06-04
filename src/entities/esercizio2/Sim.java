package entities.esercizio2;

public class Sim {

    // Attributi
    private String numeroTelefono;
    private double creditoDisponibile;
    private Chiamata[] listaChiamate;

    // Costruttore
    public Sim(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
        this.creditoDisponibile = 0.0;
        this.listaChiamate = new Chiamata[5];
    }

    // Metodo Lista Chiamate
    public void setListaChiamate(Chiamata[] nuoveChiamate) {
        if (nuoveChiamate != null && nuoveChiamate.length == 5) {
            this.listaChiamate = nuoveChiamate;
        } else {
            System.out.println("Errore nel caricamento della lista chiamate");
        }
    }

    // Metodo Stampa Sim
    public void stampaDatiSim() {
        System.out.println("============ DATI SIM ============");
        System.out.println("Numero di Telefono: " + this.numeroTelefono);
        System.out.println("Credito Disponibile: " + this.creditoDisponibile + " €");
        System.out.println("--- Ultime 5 Chiamate Effettuate ---");

        int contatore = 0;
        for (int i = 0; i < listaChiamate.length; i++) {
            Chiamata c = listaChiamate[i];
            if (c != null) {
                System.out.println((i + 1) + "Numero:" + " " + c.getNumeroChiamato() + " " + "Durata:" + " " + c.getDurataMinuti() + " " + "min");
                contatore++;
            }
        }
        if (contatore == 0) {
            System.out.println("Nessuna chiamata");
        }

    }

    public double getCreditoDisponibile() {
        return creditoDisponibile;
    }

    public void setCreditoDisponibile(double creditoDisponibile) {
        this.creditoDisponibile = creditoDisponibile;
    }
}
