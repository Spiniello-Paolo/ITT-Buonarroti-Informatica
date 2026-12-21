public class Pezzo {
    protected char rappresentazione;

    public Pezzo(char rappresentazione) {
        this.rappresentazione = rappresentazione;
    }

    char getRappresentazione() {
        return rappresentazione;
    }

    public String toString() {
        return Character.toString(rappresentazione);
    }
}
