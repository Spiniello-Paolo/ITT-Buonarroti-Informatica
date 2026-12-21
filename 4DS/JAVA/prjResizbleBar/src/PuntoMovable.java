public class PuntoMovable extends Punto implements Movable {
    public PuntoMovable(float x, float y) {
        super(x, y);
    }

    public PuntoMovable(PuntoMovable p) {
        super(p);
    }

    @Override
    public void moveUp(float movement) {
        y += movement;
    }

    @Override
    public void moveDown(float movement) {
        y -= movement;
    }

    @Override
    public void moveLeft(float movement) {
        x -= movement;
    }

    @Override
    public void moveRight(float movement) {
        x += movement;
    }
}
