package Model;

import java.util.ArrayList;

public class VerticalHorizontalPattern extends Shared {
    private PatternType type;
    private final int PATTERN1_TOT = 6;
    private final int PATTERN2_TOT = 4;
    private int length, count;
    private ArrayList<PairCoordinates> pairTrack[];


    public VerticalHorizontalPattern(PatternType type) {
        pairTrack = new ArrayList[TileType.values().length];
        for (int i = 0; i < TileType.values().length; i++) {
            pairTrack[i] = new ArrayList<PairCoordinates>();
        }
        this.type = type; //variabile per capire se il pattern si riferisce al controllo di 2 o 4 tessere contemporanee
        count = 0; // variabile per il conteggio di occorrenze
        if (type.equals(PatternType.VH_2TILES)) {
            length = 2;
        } else if (type.equals(PatternType.VH_4TILES)) {
            length = 4;
        }
    }

    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        if (type == PatternType.VH_2TILES) { //controllo pattern con 2 tessere
            runPattern(check, PATTERN1_TOT);
            printList();
            System.out.println("DELETE------------------");
            deleteIntersection();
            printList();
            return true;
        } else if (type == PatternType.VH_4TILES) { //controllo pattern con 4 tessere
            runPattern(check, PATTERN2_TOT);
            printList();
            System.out.println("DELETE------------------");
            deleteIntersection();
            return true;
        } else {
            throw new IllegalArgumentException("Type of goal not supported");
        }
    }

    private void checkSameType_Columns(Shelf check, int row, int column) {//controllo su celle adiacenti (sulla colonna)
        TileType reference = check.getTile(row, column).getType();
        if (check.getTile(row - 1, column) == null || !reference.equals(check.getTile(row - 1, column).getType())) {
        } else {
            pairTrack[TileType.valueOf(reference.toString()).ordinal()].add(new PairCoordinates(new Coordinate(row, column), new Coordinate(row - 1, column)));
        }
    }

    private void checkSameType_Rows(Shelf check, int row, int column) { //controllo su celle adiacenti (sulla riga)
        TileType reference = check.getTile(row, column).getType();
        if (check.getTile(row, column + 1) == null || !reference.equals(check.getTile(row, column + 1).getType())) {
        } else {
            pairTrack[TileType.valueOf(reference.toString()).ordinal()].add(new PairCoordinates(new Coordinate(row, column), new Coordinate(row, column + 1)));
        }

    }

    private void runPattern(Shelf check, int TOT_CHECK) { //pattern parametrico, in funzione di quale dei due Goal si vuole usare
        for (int j = ROWS - 1; j >= 0; j--) { //ottimizzazione (le tessere si inseriscono prima in fondo)
            for (int i = 0; i < COLUMNS; i++) {
                if (check.getTile(j, i) != null) { //controllo che in tale posizione sia presente una tessera
                    if (j >= length - 1) { //controllo che la tessera si uguale a quella adiacente (sopra) ad essa, e che non siano già state usate
                        checkSameType_Columns(check, j, i);
                    }
                    if (i <= (COLUMNS - length)) {
                        checkSameType_Rows(check, j, i);
                    }
                }
            }
        }
    }

    private void printList() {
        for (int i = 0; i < 6; i++) {
            System.out.print(TileType.values()[i] + " ");
            for (int j = 0; j < pairTrack[i].size(); j++) {

                System.out.print("[(" + pairTrack[i].get(j).getC1().getX() + "," + pairTrack[i].get(j).getC1().getY() + "),(" + pairTrack[i].get(j).getC2().getX() + "," + pairTrack[i].get(j).getC2().getY() + ")]");
            }
            System.out.println("");

        }
    }

    private void deleteIntersection() {
        int count = 0;
        ArrayList<Integer> toRemove[] = new ArrayList[TileType.values().length];
        for (int i = 0; i < TileType.values().length; i++) {
            toRemove[i] = new ArrayList<>();
        }
        for (int i = 0; i < TileType.values().length; i++) {
            for (int j = 0; j < pairTrack[i].size(); j++) {
                for (int z = 0; z < pairTrack[i].size(); z++) {
                    if (z != j) {
                        if (pairTrack[i].get(j).contains(pairTrack[i].get(z).getC1())) {
                            count++;
                            if (count == 2) {
                                toRemove[i].add(j);
                            }
                        }
                        if (pairTrack[i].get(j).contains(pairTrack[i].get(z).getC2())) {
                            if (count == 2) {
                                toRemove[i].add(j);
                            }
                        }

                    }
                }
                count = 0;
            }
        }

        for (int i = 0; i < TileType.values().length; i++) {
            for (int j = 0; j < toRemove[i].size(); j++) {
                pairTrack[i].remove((int) toRemove[i].get(j));
            }
        }

    }


}
