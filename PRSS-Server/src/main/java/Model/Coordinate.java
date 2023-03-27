package Model;

public class Coordinate {
    private final int x, y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean equals(Coordinate check) {
        if (check.getX() == x && check.getY() == y) {
            return true;
        }
        return false;
    }
}
