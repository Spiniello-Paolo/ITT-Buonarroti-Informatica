public class Studente extends Persona {
    private String classe;
    private final String matricola;

    public Studente(String nome, String cognome, String classe, String matricola) {
        super(nome, cognome);
        this.classe = classe;
        this.matricola = matricola;
    }

    public String getClasse() {
        return classe;
    }

    public String getMatricola() {
        return matricola;
    }

    @Override
    public String descriviAttivita() {
        return "studiare";
    }

    @Override
    public String toString() {
        return super.toString() + " " + classe + " matricola: " + matricola;
    }
}