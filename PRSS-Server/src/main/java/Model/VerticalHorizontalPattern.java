
package Model;

import java.lang.reflect.Type;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public class VerticalHorizontalPattern extends Shared {
    private PatternType type;
    private final int PATTERN1_TOT = 6;
    private final int PATTERN2_TOT = 4;
    private int length, countOccurrency, countMatch;
    private ArrayList<CoordinateSet> pairTrack[];


    public VerticalHorizontalPattern(PatternType type) {
        pairTrack = new ArrayList[TileType.values().length];
        for (int i = 0; i < TileType.values().length; i++) {
            pairTrack[i] = new ArrayList<CoordinateSet>();
        }
        this.type = type; //variabile per capire se il pattern si riferisce al controllo di 2 o 4 tessere contemporanee
        countOccurrency = 0; // variabile per il conteggio di occorrenze
        if (type.equals(PatternType.VH_2TILES)) {
            length = 2;
        } else if (type.equals(PatternType.VH_4TILES)) {
            length = 4;
        }
    }

    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        if (type == PatternType.VH_2TILES) { //controllo pattern con 2 tessere
            runPattern(check);
            delete();
            for (int i = 0; i < TileType.values().length; i++) {
                countOccurrency += pairTrack[i].size();
            }
            if (countOccurrency >= PATTERN1_TOT)
                return true;
            else
                return false;

        } else if (type == PatternType.VH_4TILES) { //controllo pattern con 4 tessere
            runPattern(check);
            delete();
            for (int i = 0; i < TileType.values().length; i++) {
                countOccurrency += pairTrack[i].size();
            }
            if (countOccurrency >= PATTERN2_TOT)
                return true;
            else
                return false;
        } else {
            throw new IllegalArgumentException("Type of goal not supported");
        }
    }


    private boolean checkSameType(Shelf check, int row, int column, TypeOfSearch type) throws InvalidParameterException { //controllo su celle adiacenti (sulla riga)
        Coordinate tempCoord[] = new Coordinate[length];
        TileType reference = check.getTile(row, column).getType();
        tempCoord[0] = new Coordinate(row, column);
        int w = 0, j = 0;
        for (int i = 1; i < length; i++) {
            if (type.equals(TypeOfSearch.CHECK_COLUMNS))
                w = i;
            else if (type.equals(TypeOfSearch.CHECK_ROWS))
                j = i;
            else {
                throw new InvalidParameterException("Not passed the right Type");
            }
            if (check.getTile(row - w, column + j) == null || !reference.equals(check.getTile(row - w, column + j).getType())) {
                return false;
            } else {
                tempCoord[i] = new Coordinate(row - w, column + j);
            }
        }
        CoordinateSet tempCoordSet = new CoordinateSet(length);
        for (int i = 0; i < tempCoord.length; i++) {
            tempCoordSet.addCoordinate(tempCoord[i]);
        }
        pairTrack[TileType.valueOf(reference.toString()).ordinal()].add(tempCoordSet);
        return true;

    }

    private void runPattern(Shelf check) { //pattern parametrico, in funzione di quale dei due Goal si vuole usare
        for (int j = ROWS - 1; j >= 0; j--) { //ottimizzazione (le tessere si inseriscono prima in fondo)
            for (int i = 0; i < COLUMNS; i++) {
                if (check.getTile(j, i) != null) { //controllo che in tale posizione sia presente una tessera
                    if (j >= length - 1) { //controllo che la tessera si uguale a quella adiacente (sopra) ad essa, e che non siano già state usate
                        checkSameType(check, j, i, TypeOfSearch.CHECK_COLUMNS);
                    }
                    if (i <= (COLUMNS - length)) {
                        checkSameType(check, j, i, TypeOfSearch.CHECK_ROWS);
                    }
                }
            }
        }
    }

    private void printList() {
        for (int i = 0; i < 6; i++) {
            System.out.print(TileType.values()[i] + " ");
            if (length == 2) {
                for (int j = 0; j < pairTrack[i].size(); j++) {
                    System.out.print("[(" + pairTrack[i].get(j).getCoordinate(0).getX() + "," + pairTrack[i].get(j).getCoordinate(0).getY() + "),(" + pairTrack[i].get(j).getCoordinate(1).getX() + "," + pairTrack[i].get(j).getCoordinate(1).getY() + ")]");
                }
            } else if (length == 4) {
                for (int j = 0; j < pairTrack[i].size(); j++) {
                    System.out.print("[(" + pairTrack[i].get(j).getCoordinate(0).getX() + "," + pairTrack[i].get(j).getCoordinate(0).getY() + "),(" + pairTrack[i].get(j).getCoordinate(1).getX() + "," + pairTrack[i].get(j).getCoordinate(1).getY() + ")," +
                            "(" + pairTrack[i].get(j).getCoordinate(2).getX() + "," + pairTrack[i].get(j).getCoordinate(2).getY() + "),(" + pairTrack[i].get(j).getCoordinate(3).getX() + "," + pairTrack[i].get(j).getCoordinate(3).getY() + ")]");
                }
            }

            System.out.println("");

        }
    }

    private void delete() {
        ArrayList<Integer> toRemove_intersection[] = new ArrayList[TileType.values().length];
        ArrayList<Integer> toRemove_duplicate[] = new ArrayList[TileType.values().length];
        for (int i = 0; i < TileType.values().length; i++) {
            toRemove_intersection[i] = new ArrayList<>();
            toRemove_duplicate[i] = new ArrayList<>();
        }
        printList();
        for (int i = 0; i < TileType.values().length; i++) { //detect intersections
            for (int j = 0; j < pairTrack[i].size(); j++) {
                for (int z = 0; z < pairTrack[i].size(); z++) {
                    if (z != j && !toRemove_intersection[i].contains(j) && !toRemove_intersection[i].contains(z)) {
                        deleteIntersection(i, j, z, toRemove_intersection);
                    }

                }
                countMatch = 0;
            }
        }
        for (int i = 0; i < TileType.values().length; i++) { //delete intersections
            for (int j = toRemove_intersection[i].size() - 1; j >= 0; j--) {
                pairTrack[i].remove((int) toRemove_intersection[i].get(j));
            }
        }

        printList();
        for (int i = 0; i < TileType.values().length; i++) { //detect duplicate
            for (int j = 0; j < pairTrack[i].size(); j++) {
                for (int z = 0; z < pairTrack[i].size(); z++) {
                    if (z != j) {
                        if (deleteDuplicate(i, j, z, toRemove_duplicate))
                            toRemove_duplicate[i].add(j);
                    }
                }
            }
        }
        for (int i = 0; i < TileType.values().length; i++) { //delete duplicate
            for (int j = toRemove_duplicate[i].size() - 1; j >= 0; j--) {
                pairTrack[i].remove((int) toRemove_duplicate[i].get(j));
            }
        }

        printList();
    }

    private boolean deleteDuplicate(int i, int j, int z, ArrayList<Integer> toRemove[]) {
        if (pairTrack[i].get(j).containsOneOf(pairTrack[i].get(z))) {
            if (!toRemove[i].contains(j) && !toRemove[i].contains(z)) {
                return true;
            }
        }
        return false;
    }

    private void deleteIntersection(int i, int j, int z, ArrayList<Integer> toRemove[]) {
        if (pairTrack[i].get(j).containsOneOf(pairTrack[i].get(z))) {
            countMatch++;
            if (countMatch == length)
                toRemove[i].add(j);
        }

    }
    

}
