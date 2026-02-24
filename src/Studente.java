public class Studente {

    private String nome;
    private String cognome;
    private int età;

    public Studente(String nome, String cognome, int età) {
        this.nome = nome;
        this.cognome = cognome;
        this.età = età;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getEta() {
        return età;
    }

    public String getDescrizione() {
        return nome + " " + cognome + ", " + età + " anni";
    }
}
