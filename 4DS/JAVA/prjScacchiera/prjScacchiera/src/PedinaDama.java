public abstract class PedinaDama extends Pezzo implements isPedina{
    protected int posizioneX;
    protected int posizioneY;

    public PedinaDama(int posizioneX, int posizioneY) {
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

    public String toString() {
        return "PedinaDama: " + rappresentazione +
                "\nPosX: " + (posizioneX+1) + " PosY: " + (posizioneY+1);
    }
}