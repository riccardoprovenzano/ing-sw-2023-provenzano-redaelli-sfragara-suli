package Model;

import java.io.Serializable;

public class CoordinateSet {
    private final Coordinate[] c;
    private final int length;

    public CoordinateSet(int length) {
        this.length = length;
        c = new Coordinate[this.length];
    }


    public boolean containsOneOf(CoordinateSet check) {
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < check.length; j++) {
                if (check.getCoordinate(j).getX() == c[i].getX() && check.getCoordinate(j).getY() == c[i].getY())
                    return true;
            }
        }
        return false;
    }

    public Coordinate getCoordinate(int index) {
        return c[index];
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