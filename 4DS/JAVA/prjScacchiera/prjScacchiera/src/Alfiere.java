public class Alfiere extends PedinaScacchi {
    public Alfiere(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'A';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if (nuovaX - posizioneX == nuovaY - posizioneY) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else {
            return "Posizione non valida";
        }
    }
}
