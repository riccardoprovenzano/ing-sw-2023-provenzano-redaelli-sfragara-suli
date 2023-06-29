
package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Coordinate;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;

import java.io.Serializable;
import java.util.ArrayList;

public class VerticalHorizontalPattern extends Shared implements Serializable {
    private final PatternType type;
    private int indexPairTrack;
    private boolean[][] alreadyChecked;

    /**
     * Constructor VerticalHorizontal creates a new VerticalHorizontal instance.
     * @param type pattern type
     */
    public VerticalHorizontalPattern(PatternType type) {
        super();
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

    /**
     * Count the number of occurrence of the pattern selected (six groups each containing at least 2 tiles of the same type
     * or four groups each containing at least 4 tiles of the same type).
     * @param check Shelf to be checked
     * @return true if the number of occurrence is at least 6 (for the pattern with 2 tiles) or 4 (for the pattern with 4 tiles), false otherwise.
     */
    public boolean checkPattern(Shelf check){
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

    /**
     * Check if the number of adjacent tiles is more than the requirement (PATTERN variable), and mark all the tiles already checked.
     * @param check  Shelf where to check the pattern.
     * @param row index of the row where to start checking
     * @param column index of the column where to start checking
     * @param PATTERN number of tiles to check (2 tiles of the same type or 4 tiles of the same type)
     * @return true if the number of adjacent tiles is more than the requirement, false otherwise
     */
    private boolean checkSameType(Shelf check, int row, int column, int PATTERN){
        ArrayList<Coordinate> pairTrack = new ArrayList<>();
        pairTrack.add(new Coordinate(row, column));
        setPairTrack(check, pairTrack);
        indexPairTrack = 0;
        setChecked(pairTrack);

        return pairTrack.size() >= PATTERN;
    }

    /**
     * Run all the methods used in order to count the occurrence of the pattern, by iterating through the shelf "check"
     * @param check Shelf where to check the pattern.
     * @param PATTERN_TOT number of adjacent tiles to find in order to find a match.
     * @param PATTERN_OCCURRENCE number of pattern's occurrence to find in order to verify the VerticalHorizontal pattern.
     * @return true if the VerticalHorizontal pattern is verified, false otherwise.
     */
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

    /**
     * Mark all the tiles stored in "pairTrack" as already seen, in order to avoid waste of performance and time.
     * @param pairTrack ArrayList containing the list of tiles that need to be marked.
     */
    private void setChecked(ArrayList<Coordinate> pairTrack) {
        for (Coordinate coordinate : pairTrack) {
            alreadyChecked[coordinate.x()][coordinate.y()] = true;
        }
    }

    /**
     * Recursive method, it populates the ArrayList "pairTrack" (by using the methods CheckAdjacentColumn and CheckAdjacentRow),
     * in order to see how many adjacent (and with the same type) tiles there are. It iterates
     * all the Coordinates stored in "pairTrack" in order to mark all the tiles (of the same type) connected.
     * @param check Shelf where to check the pattern.
     * @param pairTrack ArrayList of adjacent tiles, belonging to the same group of tiles.
     */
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

    /**
     * Populate the ArrayList "pairTrack" by checking if the reference is equal to the tile with the same column, and different row
     * @param check Shelf where to check the pattern.
     * @param pairTrack  ArrayList of adjacent tiles, belonging to the same group of tiles.
     * @param reference TileType used as reference for the group of tiles that we are checking.
     * @param i index of the new row
     * @return return true if there is no match between the reference and the tile in the position given. False otherwise.
     */
    private boolean checkAdjacentRow(Shelf check, ArrayList<Coordinate> pairTrack, TileType reference, int i) {
        if (check.getTile(i, pairTrack.get(indexPairTrack).y()) != null && check.getTile(i, pairTrack.get(indexPairTrack).y()).getType().equals(reference)) {
            if (contains(pairTrack, i, pairTrack.get(indexPairTrack).y()))
                pairTrack.add(new Coordinate(i, pairTrack.get(indexPairTrack).y()));
        }else{
            return true;
        }
        return false;
    }
    /**
     * Populate the ArrayList "pairTrack" by checking if the reference is equal to the tile with the same row, and different column
     * @param check Shelf where to check the pattern.
     * @param pairTrack  ArrayList of adjacent tiles, belonging to the same group of tiles.
     * @param reference TileType used as reference for the group of tiles that we are checking.
     * @param i index of the new row
     * @return return true if there is no match between the reference and the tile in the position given. False otherwise.
     */
    private boolean checkAdjacentColumn(Shelf check, ArrayList<Coordinate> pairTrack, TileType reference, int i) {
        if (check.getTile(pairTrack.get(indexPairTrack).x(),i) != null && check.getTile(pairTrack.get(indexPairTrack).x(),i).getType().equals(reference)) {
            if (contains(pairTrack, pairTrack.get(indexPairTrack).x(), i))
                pairTrack.add(new Coordinate(pairTrack.get(indexPairTrack).x(),i));
        }else{
            return true;
        }
        return false;
    }

    /**
     * Check if "pairTrack" already have a specific Coordinate (so a specific Tile)
     * @param pairTrack ArrayList of adjacent tiles, belonging to the same group of tiles.
     * @param row row of the tile we want to check
     * @param column column of the tile we want to check
     * @return false if the tile is already inside "pairTrack", true otherwise
     */
    private boolean contains(ArrayList<Coordinate> pairTrack, int row, int column){
        for (Coordinate coordinate : pairTrack) {
            if (coordinate.x() == row && coordinate.y() == column)
                return false;
        }
        return true;
    }
}
