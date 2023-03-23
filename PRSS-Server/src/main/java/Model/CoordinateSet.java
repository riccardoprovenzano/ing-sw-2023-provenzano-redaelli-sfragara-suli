package Model;

public class CoordinateSet {
    private Coordinate c1, c2, c3, c4;

    public CoordinateSet(Coordinate c1, Coordinate c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    public CoordinateSet(Coordinate c1, Coordinate c2, Coordinate c3, Coordinate c4){
        this.c1 = c1;
        this.c2 = c2;
        this.c3 = c3;
        this.c4 = c4;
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
