public class CilindroMovable extends Cilindro implements Movable {
    public CilindroMovable(CerchioMovable p, int a) {
        super(p, a);
    }

    public CilindroMovable(CilindroMovable c) {
        super(c);
        base = new CerchioMovable((CerchioMovable) c.base);
    }

    @Override
    public void moveUp(float movement) {
        ((CerchioMovable)base).moveUp(movement);
    }

    @Override
    public void moveDown(float movement) {
        ((CerchioMovable)base).moveDown(movement);
    }

    @Override
    public void moveLeft(float movement) {
        ((CerchioMovable)base).moveLeft(movement);
    }

    @Override
    public void moveRight(float movement) {
        ((CerchioMovable)base).moveRight(movement);
    }
}
