
package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;

import java.io.Serializable;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public class VerticalHorizontalPattern extends Shared implements Serializable {
    private final PatternType type;
    private int indexPairTrack;
    private boolean[][] alreadyChecked;

    public VerticalHorizontalPattern(PatternType type, String imagePath) {
        super();
        setImagePath(imagePath);
        if(type.equals(PatternType.VH_2TILES)){
            setName("Six groups of two:");
            setDescription(": six groups each containing at least 2 tiles of the same type (not necessarily in the depicted shape). \n" +
                    "The tiles of one group can be different from those of another group");
        }else{
            setName("Four groups of four:");
            setDescription(": four groups each containing at least 4 tiles of the same type (not necessarily in the depicted shape). \n" +
                    "The tiles of one group can be different from those of another group.");
        }
        this.type = type;
        indexPairTrack = 0;

        if(type == PatternType.VH_2TILES){
            setName("Six groups of two tiles ");
            setDescription("""

                    ╔═══════════════════════════════════════════════════════╗
                    ║                                                       ║
                    ║                                                       ║
                    ║                                                       ║
                    ║       _ _ _ _                                         ║
                    ║      ╵ ╔════╗ ╵   Six groups each containing at       ║
                    ║      ╵ ║ ══ ║ ╵   least 2 tiles of the same type      ║
                    ║      ╵ ╠════╣ ╵   (not necessarily in the depicted    ║
                    ║      ╵ ║ ══ ║ ╵   shape). The tiles of one group can  ║
                    ║      ╵ ╚════╝ ╵   be different from those of another  ║
                    ║      ╵--------╵   group.                              ║
                    ║          x6                                           ║
                    ║                                                       ║
                    ║                                                       ║
                    ╚═══════════════════════════════════════════════════════╝
                    """);
            String[] smallDescr = {
                            "╔═════════════════════╗" ,
                            "║       _ _ _ _       ║" ,
                            "║      | ╔═══╗ |      ║" ,
                            "║        ║ ═ ║        ║" ,
                            "║   x6 | ╠═══╣ |      ║" ,
                            "║        ║ ═ ║        ║" ,
                            "║      | ╚═══╝ |      ║" ,
                            "║       -------       ║" ,
                            "║  SIX GROUPS OF TWO  ║" ,
                            "╚════════╦═══╦════════╝" ,
                            "         ╚═══╝"
            };
            setSmallDescr(smallDescr);
        } else if (type == PatternType.VH_4TILES) {
            setName("Four groups of four tiles ");
            setDescription("""

                    ╔═══════════════════════════════════════════════════════╗
                    ║                                                       ║
                    ║       _ _ _ _                                         ║
                    ║      ╵ ╔════╗ ╵                                       ║
                    ║      ╵ ║ ══ ║ ╵                                       ║
                    ║      ╵ ╠════╣ ╵   Four groups each containing at      ║
                    ║      ╵ ║ ══ ║ ╵   least 4 tiles of the same type      ║
                    ║  x4  ╵ ╠════╣ ╵   (not necessarily in the depicted    ║
                    ║      ╵ ║ ══ ║ ╵   shape). The tiles of one group can  ║
                    ║      ╵ ╠════╣ ╵   be different from those of another  ║
                    ║      ╵ ║ ══ ║ ╵   group.                              ║
                    ║      ╵ ╚════╝ ╵                                       ║
                    ║      ╵--------╵                                       ║
                    ║                                                       ║
                    ╚═══════════════════════════════════════════════════════╝
                    """);

            String[] smallDescr = {
                            "╔═════════════════════╗" ,
                            "║       _ _ _ _       ║" ,
                            "║      | ╔══╗  |      ║" ,
                            "║        ╠══╣         ║" ,
                            "║      | ╠══╣  |  x4  ║" ,
                            "║        ╠══╣         ║" ,
                            "║      | ╚══╝  |      ║" ,
                            "║       -------       ║" ,
                            "║ FOUR GROUPS OF FOUR ║" ,
                            "╚════════╦═══╦════════╝" ,
                            "         ╚═══╝"
            };
            setSmallDescr(smallDescr);
        }

    }

    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        if(type == PatternType.VH_2TILES){
            int PATTERN1_TOT = 6;
            int PATTERN1_OCCURRENCE = 2;
            return runPattern(check, PATTERN1_TOT, PATTERN1_OCCURRENCE);
        } else if (type == PatternType.VH_4TILES) {
            int PATTERN2_TOT = 4;
            int PATTERN2_OCCURRENCE = 4;
            return runPattern(check, PATTERN2_TOT, PATTERN2_OCCURRENCE);
        }
        return false;
    }


    private boolean checkSameType(Shelf check, int row, int column, int PATTERN) throws InvalidParameterException {
        ArrayList<Coordinate> pairTrack = new ArrayList<>();
        pairTrack.add(new Coordinate(row, column));
        setPairTrack(check, pairTrack);
        indexPairTrack = 0;
        setChecked(pairTrack);

        return pairTrack.size() >= PATTERN;
    }

    private boolean runPattern(Shelf check, int PATTERN_TOT, int PATTERN_OCCURRENCE) {
        int count =0;
        alreadyChecked = new boolean[check.ROWS][check.COLUMNS];
        for (int i = check.ROWS - 1; i >= 0; i--) {
            for (int j = 0; j < check.COLUMNS; j++) {
                if (check.getTile(i, j) != null && !alreadyChecked[i][j]) {
                    if (checkSameType(check, i, j, PATTERN_OCCURRENCE)) {
                        count++;
                        if (count == PATTERN_TOT) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private void setChecked(ArrayList<Coordinate> pairTrack) {
        for (Coordinate coordinate : pairTrack) {
            alreadyChecked[coordinate.x()][coordinate.y()] = true;
        }
    }

    private void setPairTrack(Shelf check, ArrayList<Coordinate> pairTrack){
        if(indexPairTrack < pairTrack.size()) {
            TileType reference = check.getTile(pairTrack.get(indexPairTrack).x(), pairTrack.get(indexPairTrack).y()).getType();
            for (int i = pairTrack.get(indexPairTrack).y() + 1; i < check.COLUMNS; i++) {
                if (checkAdjacentColumn(check, pairTrack, reference, i)) break;
            }

            for (int i = pairTrack.get(indexPairTrack).y() - 1; i >= 0; i--) {
                if (checkAdjacentColumn(check, pairTrack, reference, i)) break;
            }

            for (int i = pairTrack.get(indexPairTrack).x() - 1; i >= 0; i--) {
                if (checkAdjacentRow(check, pairTrack, reference, i)) break;
            }

            for (int i = pairTrack.get(indexPairTrack).x() + 1; i < check.ROWS; i++) {
                if (checkAdjacentRow(check, pairTrack, reference, i)) break;
            }
            indexPairTrack++;
            setPairTrack(check, pairTrack);
        }

    }

    private boolean checkAdjacentRow(Shelf check, ArrayList<Coordinate> pairTrack, TileType reference, int i) {
        if (check.getTile(i, pairTrack.get(indexPairTrack).y()) != null && check.getTile(i, pairTrack.get(indexPairTrack).y()).getType().equals(reference)) {
            if (contains(pairTrack, i, pairTrack.get(indexPairTrack).y()))
                pairTrack.add(new Coordinate(i, pairTrack.get(indexPairTrack).y()));
        }else{
            return true;
        }
        return false;
    }

    private boolean checkAdjacentColumn(Shelf check, ArrayList<Coordinate> pairTrack, TileType reference, int i) {
        if (check.getTile(pairTrack.get(indexPairTrack).x(),i) != null && check.getTile(pairTrack.get(indexPairTrack).x(),i).getType().equals(reference)) {
            if (contains(pairTrack, pairTrack.get(indexPairTrack).x(), i))
                pairTrack.add(new Coordinate(pairTrack.get(indexPairTrack).x(),i));
        }else{
            return true;
        }
        return false;
    }
    private boolean contains(ArrayList<Coordinate> pairTrack, int row, int column){
        for (Coordinate coordinate : pairTrack) {
            if (coordinate.x() == row && coordinate.y() == column)
                return false;
        }
        return true;
    }
}
