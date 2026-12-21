public class Letargo {
    private int durata;
    private int meseInizio;

    public Letargo(int giorni, int meseInizio) {
        durata = giorni;
        this.meseInizio = meseInizio;
    }

    public double getImpatto() {
        return 1 - (double) (durata / 1000);
    }

    public int getDurata() {
        return durata;
    }
}
