package Listener;

import Model.GameView;
import Model.Tile;

public interface GameListener {
    void newTurn(GameView gameView);
    void getNewSelectedTiles(GameView gameView);
}
