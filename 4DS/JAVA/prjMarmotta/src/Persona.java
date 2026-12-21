public class Persona {
    private String nome;
    private String tipo;
    private Tool[] utensili;
    private int nTool;
    private int forza;

    public Persona(String n, String t) {
        nome = n;
        tipo = t;
        utensili = new Tool[5];
        nTool = 0;
        forza = 0;
    }

    public int getForza() {
        return forza;
    }

    public String getNome() {
        return nome;
    }

    public void eseguiAzione(Azione a) {
        forza += a.getImpatto();
    }

    public void aggiungiUtensile(Tool t) {
        if (nTool < utensili.length) {
            utensili[nTool++] = t;
        }
        else throw new IndexOutOfBoundsException("Hai finito lo spazio nello zaino.");
    }
}
