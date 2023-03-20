package Model;

public class VerticalHorizontalPattern extends Shared {
    private final int PATTERN1 = 2;
    private final int PATTERN2 = 4;
    private final int PATTERN1_TOT = 6;
    private final int PATTERN2_TOT = 4;
    private boolean alreadyChecked[][]; //array per capire quali tessere mi hanno già dato corrispondenze
    private int length, count;
    private boolean skip;

    public VerticalHorizontalPattern(int length) {
        this.length = length; //variabile per capire se il pattern si riferisce al controllo di 2 o 4 tessere contemporanee
        alreadyChecked = new boolean[ROWS][COLUMNS];
        count = 0; // variabile per il conteggio di occorrenze
        skip = false; // variabile per saltare un controllo in caso di corrispondenza già trovata (per evitare che si trovi corrispondenza verticale e orizzontale dalla stessa cella
    }

    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        if (length == PATTERN1) { //controllo pattern con 2 tessere
            return runPattern(check, PATTERN1_TOT);
        } else if (length == PATTERN2) { //controllo pattern con 4 tessere
            return runPattern(check, PATTERN2_TOT);
        } else {
            throw new IllegalArgumentException("Type of goal not supported");
        }
    }

    private boolean checkSameType_Columns(Shelf check, int length, int row, int column) {//controllo su celle adiacenti (sulla colonna)
        for (int i = 1; i < length; i++) {
            if (check.getTile(row - i, column) == null || !check.getTile(row, column).getType().equals(check.getTile(row - i, column).getType())
                    || alreadyChecked[row][column] || alreadyChecked[row - 1][column]) {
                return false;
            }
        }
        return true;
    }

    private boolean checkSameType_Rows(Shelf check, int length, int row, int column) { //controllo su celle adiacenti (sulla riga)
        for (int i = 1; i < length; i++) {
            if (check.getTile(row, column + i) == null || !check.getTile(row, column).getType().equals(check.getTile(row, column + i).getType()) ||
                    alreadyChecked[row][column] || alreadyChecked[row][i + column]) {
                return false;
            }
        }
        return true;
    }

    private boolean runPattern(Shelf check, int TOT_CHECK) { //pattern parametrico, in funzione di quale dei due Goal si vuole usare
        for (int j = ROWS - 1; j >= 0; j--) { //ottimizzazione (le tessere si inseriscono prima in fondo)
            for (int i = 0; i < COLUMNS; i++) {
                if (check.getTile(j, i) != null) { //controllo che in tale posizione sia presente una tessera
                    if (j >= length - 1 && checkSameType_Columns(check, length, j, i)) { //controllo che la tessera si uguale a quella adiacente (sopra) ad essa, e che non siano già state usate
                        count++; //aumento il numero di occorrenze
                        if (count == TOT_CHECK) {
                            count = 0;//reset variabili
                            resetAlreadyChecked();
                            return true;
                        }
                        setChecked_row(j, i);
                        skip = true;
                    }
                    if (!skip) {
                        if (i <= (COLUMNS - length) && checkSameType_Rows(check, length, j, i)) {
                            count++;
                            if (count == TOT_CHECK) {
                                count = 0;
                                resetAlreadyChecked();
                                System.out.println("DAJE ROMA");
                                return true;
                            }
                            setChecked_column(j, i);
                        }
                    }
                }
                skip = false;
            }
        }
        count = 0;
        resetAlreadyChecked();
        return false;
    }

    private void setChecked_row(int row, int column) { //setto le celle come già usate
        for (int i = 0; i < length; i++) {
            alreadyChecked[row - i][column] = true;
        }
    }

    private void setChecked_column(int row, int column) { //setto le celle come già usate
        for (int i = 0; i < length; i++) {
            alreadyChecked[row][column + i] = true;
        }
    }

    private void resetAlreadyChecked() { //reinizializza la matrice a false
        for (int i = 0; i < COLUMNS; i++) {
            for (int j = 0; j < ROWS; j++) {
                alreadyChecked[j][i] = false;
            }
        }
    }

}
