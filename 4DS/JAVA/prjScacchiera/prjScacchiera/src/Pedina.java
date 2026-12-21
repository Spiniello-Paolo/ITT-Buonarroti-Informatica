public class Pedina extends PedinaDama {
    Pedina(int x, int y) {
        super(x, y);
        rappresentazione = 'P';
    }

    @Override
    public String spostamento(int nuovaX, int nuovaY) {
        if ((nuovaX == posizioneX + 1 || nuovaX == posizioneX - 1) && (nuovaY == posizioneY + 1 || nuovaY == posizioneY - 1)) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
