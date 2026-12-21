public class Circle implements Resizable {
    protected Punto centro;
    protected float raggio;

    public Circle(Punto p, float r) {
        Punto centro = new Punto(p);
        raggio = r;
    }

    public Circle(Circle c) {
        this.centro = c.centro;
        this.raggio = c.raggio;
    }

    public float getRaggio() {
        return raggio;
    }

    public Punto getCentro() {
        return centro;
    }

    public void setRaggio(int r) {
        this.raggio = r;
    }

    public void setCentro(Punto c) {
        centro = new Punto(c);
    }

    public void resize(float percentuale) {
        raggio *= percentuale / 100;
    }

    public String toString() {
        return "Centro --> X:" + centro.getX() + " Y: " + centro.getY() +
                "\nraggio: " + raggio;
    }
}
