public abstract class PedinaScacchi extends Pezzo implements isPedina {
    protected int posizioneX;
    protected int posizioneY;

    public PedinaScacchi(int posizioneX, int posizioneY) {
        super(' ');
        this.posizioneX = posizioneX;
        this.posizioneY = posizioneY;
    }

    int getPosizioneX() {
        return posizioneX;
    }

    int getPosizioneY() {
        return posizioneY;
    }

    public abstract String spostamento(int nuovaX, int nuovaY);

    public String toString() {
        return "PedinaScacchi: " + rappresentazione +
                "\nPosX: " + (posizioneX+1) + " PosY: " + (posizioneY+1);
    }
}
