package View;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import java.rmi.RemoteException;
import java.util.ArrayList;

public abstract class View {

    public void run() throws RemoteException {
        System.out.println("a");
    }

    public abstract void showReceivedBoard(BoardView boardView);

    public abstract void showSelectedTiles(Tile[] tiles);

    public abstract void showShelf(ShelfView shelfView);

    public abstract void visualizeTurn(GameView gameView);
    public abstract void showPoints(int points);

    public void showAllTokens(Token achievement) {
    }
    public void lostToken(Token newToken, String player) {
    }
    public void showPersonalGoal() {
    }
    public void showSharedGoals(){
    }
    public void theWinnerIs(String winner){
    }

    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {
    }
}
