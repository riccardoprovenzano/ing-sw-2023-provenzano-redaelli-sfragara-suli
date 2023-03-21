package Model;

public class PairCoordinates {
    private Coordinate c1, c2;

    public PairCoordinates(Coordinate c1, Coordinate c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    public boolean contains(Coordinate check) {
        if ((check.getX() == c1.getX() && check.getY() == c1.getY()) || (check.getX() == c2.getX() && check.getY() == c2.getY()))
            return true;
        return false;
    }

    public Coordinate getC1() {
        return c1;
    }

    public Coordinate getC2() {
        return c2;
    }


}
