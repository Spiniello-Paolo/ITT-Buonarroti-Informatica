public class Animale {
    private String nome;
    private String tipo;
    private Letargo letargo;
    private int forza;

    public Animale(String n, String t, Letargo l) {
        nome = n;
        tipo = t;
        letargo = l;
        forza = 0;
    }

    public Animale(String n, String t) {
        nome = n;
        tipo = t;
        letargo = null;
        forza = 0;
    }

    public void eseguiAzione(Azione a) {
        forza += a.getImpatto();
    }

    public int getForza() {
        return forza;
    }

    public String getNome() {
        return nome;
    }

    public void vaInLetargo(Letargo l) {
        if (letargo != null) {
            forza = (int) (forza * letargo.getImpatto());
        }
        else {
            forza =  (int) (forza * l.getImpatto());
        }
    }
}
