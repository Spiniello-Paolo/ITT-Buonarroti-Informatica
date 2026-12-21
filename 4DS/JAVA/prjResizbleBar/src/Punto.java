public class Punto {
    protected float x;
    protected float y;

    public Punto(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Punto(Punto p) {
        this.x = p.x;
        this.y = p.y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public String toString() {
        return "X: " + x +
                " Y: " + y;
    }
}
