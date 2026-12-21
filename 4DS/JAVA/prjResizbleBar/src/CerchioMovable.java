public class CerchioMovable extends Circle implements Movable {
    public CerchioMovable(PuntoMovable p, int r) {
        super(p, r);
        centro = new PuntoMovable(p);
    }

    public CerchioMovable(CerchioMovable c) {
        super(c);
        centro = new PuntoMovable((PuntoMovable) c.centro);
    }


    @Override
    public void moveUp(float movement) {
        ((PuntoMovable)centro).moveUp(movement);
    }

    @Override
    public void moveDown(float movement) {
        ((PuntoMovable)centro).moveDown(movement);
    }

    @Override
    public void moveLeft(float movement) {
        ((PuntoMovable)centro).moveLeft(movement);
    }

    @Override
    public void moveRight(float movement) {
        ((PuntoMovable)centro).moveRight(movement);
    }
}
