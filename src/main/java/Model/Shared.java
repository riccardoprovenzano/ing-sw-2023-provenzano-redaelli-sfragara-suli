package Model;


public abstract class Shared {

    private int[] sPoints;

    public Shared(int numOfPlayers) {
        if (numOfPlayers == 2)
            sPoints = new int[]{8, 4};
        if (numOfPlayers == 3)
            sPoints = new int[]{8, 6, 4};
        if (numOfPlayers == 4)
            sPoints = new int[]{8, 6, 4, 2};
    }

    public int getPoints(int index) {
        return this.sPoints[index];
    }

    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;

    public void setRomanNum(char romanNum) {
        this.romanNum = romanNum;
    }

    public char getRomanNum() {
        return romanNum;
    }
}

