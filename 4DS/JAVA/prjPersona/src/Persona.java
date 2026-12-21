public class Persona {
    private String nome;
    private String cognome;
    private final int id;
    private static int nID = 0;


    public Persona(String nome, String cognome) {
        nID++;
        this.nome = nome;
        this.cognome = cognome;
        id = nID;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getId() {
        return id;
    }

    public String descriviAttivita() {
        return "camminare";
    }

    public String saluta() {
        return "Ciao!";
    }

    public String saluta(String momento) {
        return "Ciao, buon " + momento;
    }

    public String saluta(boolean formale) {
        if (formale) return "Salve.";
        return "Uè!";
    }

    @Override
    public String toString() {
        return nome + " " + cognome + " ID:" + id;
    }
}