
package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;

import java.io.Serializable;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public class VerticalHorizontalPattern extends Shared implements Serializable {
    private final PatternType type;
    private final int PATTERN1_TOT = 6;
    private final int PATTERN1_OCCURRENCY = 2;
    private final int PATTERN2_TOT = 4;
    private final int PATTERN2_OCCURRENCY = 4;
    private int indexPairTrack;
    private int length, countOccurrency, countMatch;

    private boolean[][] alreadyChecked; //array per capire quali tessere mi hanno già dato corrispondenze


    public VerticalHorizontalPattern(PatternType type) {
        super();
        this.type = type;
        indexPairTrack = 0;
    }

    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        if(type == PatternType.VH_2TILES){
            return runPattern(check, PATTERN1_TOT, PATTERN1_OCCURRENCY);
        } else if (type == PatternType.VH_4TILES) {
            return runPattern(check, PATTERN2_TOT, PATTERN2_OCCURRENCY);
        }
        return false;
    }


    private boolean checkSameType(Shelf check, int row, int column, int PATTERN) throws InvalidParameterException { //controllo su celle adiacenti
        ArrayList<Coordinate> pairTrack = new ArrayList<Coordinate>();
        pairTrack.add(new Coordinate(row, column));
        setPairTrack(check, pairTrack);
        indexPairTrack = 0;
        setChecked(pairTrack);

        if(pairTrack.size() >= PATTERN){
            return true;
        }
        return false;
    }

    private boolean runPattern(Shelf check, int PATTERN_TOT, int PATTERN_OCCURRENCY) { //pattern parametrico, in funzione di quale dei due Goal si vuole usare
        int count =0;
        alreadyChecked = new boolean[check.ROWS][check.COLUMNS];
        for (int i = check.ROWS - 1; i >= 0; i--) {
            for (int j = 0; j < check.COLUMNS; j++) {
                if (check.getTile(i, j) != null && !alreadyChecked[i][j]) { //controllo che in tale posizione sia presente una tessera
                    if (checkSameType(check, i, j, PATTERN_OCCURRENCY)) { //controllo che la tessera si uguale a quella adiacente (sopra) ad essa, e che non siano già state usate
                        count++; //increase number of occurrency
                        if (count == PATTERN_TOT) {
                            return true;
                        }
                    }

                }
            }
        }
        return false;
    }

    private void setChecked(ArrayList<Coordinate> pairTrack) { //setto le celle come già usate
        for(int i = 0; i < pairTrack.size(); i++){
            alreadyChecked[pairTrack.get(i).getX()][pairTrack.get(i).getY()] = true;
        }
    }

    private void setPairTrack(Shelf check, ArrayList<Coordinate> pairTrack){
        if(indexPairTrack < pairTrack.size()) {
            TileType reference = check.getTile(pairTrack.get(indexPairTrack).getX(), pairTrack.get(indexPairTrack).getY()).getType(); //reference
            for (int i = pairTrack.get(indexPairTrack).getY() + 1; i < check.COLUMNS; i++) { //iterate to the right
                if (check.getTile(pairTrack.get(indexPairTrack).getX(),i) != null && check.getTile(pairTrack.get(indexPairTrack).getX(),i).getType().equals(reference)) { //if i found a occurrency
                    if (!contains(pairTrack, pairTrack.get(indexPairTrack).getX(),i)) //if not already in, then i add it
                        pairTrack.add(new Coordinate(pairTrack.get(indexPairTrack).getX(),i));
                }else{
                    break;
                }
            }

            for (int i = pairTrack.get(indexPairTrack).getY() - 1; i >= 0; i--) { //iterate to the left
                if (check.getTile(pairTrack.get(indexPairTrack).getX(),i) != null && check.getTile(pairTrack.get(indexPairTrack).getX(),i).getType().equals(reference)) { //if i found a occurrency
                    if (!contains(pairTrack, pairTrack.get(indexPairTrack).getX(),i)) //if not already in, then i add it
                        pairTrack.add(new Coordinate(pairTrack.get(indexPairTrack).getX(),i));
                }else{
                    break;
                }
            }

            for (int i = pairTrack.get(indexPairTrack).getX() - 1; i >= 0; i--) { //iterate up
                if (check.getTile(i, pairTrack.get(indexPairTrack).getY()) != null && check.getTile(i, pairTrack.get(indexPairTrack).getY()).getType().equals(reference)) { //if i found a occurrency
                    if (!contains(pairTrack, i,pairTrack.get(indexPairTrack).getY())) //if not already in, then i add it
                        pairTrack.add(new Coordinate(i, pairTrack.get(indexPairTrack).getY()));
                }else{
                    break;
                }
            }

            for (int i = pairTrack.get(indexPairTrack).getX() + 1; i < check.ROWS; i++) { //iterate down
                if (check.getTile(i, pairTrack.get(indexPairTrack).getY()) != null && check.getTile(i, pairTrack.get(indexPairTrack).getY()).getType().equals(reference)) { //if i found a occurrency
                    if (!contains(pairTrack, i,pairTrack.get(indexPairTrack).getY())) //if not already in, then i add it
                        pairTrack.add(new Coordinate(i, pairTrack.get(indexPairTrack).getY()));
                }else{
                    break;
                }
            }

            indexPairTrack++;
            setPairTrack(check, pairTrack);
        }

    }

    private boolean contains(ArrayList<Coordinate> pairTrack, int row, int column){
        for(int i = 0; i < pairTrack.size(); i++){
            if(pairTrack.get(i).getX() == row && pairTrack.get(i).getY() == column)
                return true;
        }
        return false;
    }



}
