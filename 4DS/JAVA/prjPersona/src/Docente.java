public class Docente extends Persona{
    private String dipartimento;
    private String codiceDipartimentale;

    public Docente(String nome, String cognome, String dipartimento) {
        super(nome, cognome);
        this.dipartimento = dipartimento;
        this.codiceDipartimentale = dipartimento.substring(0, 3) + dipartimento.substring(dipartimento.length() - 3, dipartimento.length());
    }

    public String getDipartimento() {
        return dipartimento;
    }

    public String getCodiceDipartimentale() {
        return codiceDipartimentale;
    }

    @Override
    public String descriviAttivita() {
        return "corregge";
    }

    @Override
    public String toString() {
        return super.toString() + " dipartimento di " + dipartimento + " codice:" + codiceDipartimentale;
    }
}