/*

package Model;

public class CoordinateSet {
    private Coordinate c[];
    int length;

    public CoordinateSet(int length) {
        this.length = length;
        c = new Coordinate[this.length];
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

    public int lastFree() {
        for (int i = 0; i < length; i++) {
            if (c[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public void addCoordinate(Coordinate add) throws IndexOutOfBoundsException {
        int index = lastFree();
        if (index == -1) {
            throw new IndexOutOfBoundsException();
        } else {
            c[index] = add;
        }
    }
}
*/