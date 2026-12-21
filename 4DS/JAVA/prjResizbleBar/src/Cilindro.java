public class Cilindro implements Resizable {
    protected Circle base;
    protected float altezza;

    public Cilindro(Circle b, float altezza) {
        base = new Circle(b);
    }

    public Cilindro(Cilindro c) {
        this.base = new Circle(c.base);
        this.altezza = c.altezza;
    }

    public float getAltezza() {
        return altezza;
    }

    public Circle getBase() {
        return base;
    }

    public void setAltezza(float a) {
        altezza = a;
    }

    public void setBase(Circle c) {
        base = new Circle(c);
    }

    public void resize(float percent) {
        base.resize(percent);
        altezza *= percent / 100;
    }

    public String toString() {
        return "Base --> " + base.toString() +
                "\nAltezza: " + altezza;
    }
}
