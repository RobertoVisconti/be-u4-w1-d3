package entities.esercizio2;

public class Main {
    static void main(String[] args) {
        Sim miaSim = new Sim("332-1345678");
        miaSim.stampaDatiSim();

        miaSim.setCreditoDisponibile(25.50);

        Chiamata[] registroChiamate = new Chiamata[5];
        registroChiamate[0] = new Chiamata(7, "340-1112223");
        registroChiamate[1] = new Chiamata(24, "340-1112224");
        registroChiamate[2] = new Chiamata(18, "340-1112225");
        registroChiamate[3] = new Chiamata(37, "340-2222223");
        registroChiamate[4] = new Chiamata(45, "345-1112223");

        miaSim.setListaChiamate(registroChiamate);
        miaSim.stampaDatiSim();
    }
}
