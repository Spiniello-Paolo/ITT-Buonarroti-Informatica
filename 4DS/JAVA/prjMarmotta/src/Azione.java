public class Azione {
    private String nome;
    private int impatto;

    public Azione(String n, int i) {
        nome = n;
        impatto = i;
    }

    public int getImpatto() {
        return impatto;
    }

    public String getNome() {
        return nome;
    }
}
