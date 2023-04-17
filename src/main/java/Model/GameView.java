package Model;


import java.io.Serializable;
import java.rmi.RemoteException;

public class GameView implements Serializable {
    Game model;
    Player turn;
    Token tokenInGame;
    Tile[] selectedTiles;

    public GameView(Game model) throws RemoteException {
        super();
        this.model = model;
        this.turn = model.getTurn();
        this.tokenInGame = model.getGameToken();
        this.selectedTiles = model.getSelectedTile();

    }

    public Player getPlayerInTurn(){
        return this.turn;
    }

    public Token getTokenInGame(){
        return this.tokenInGame;
    }

    public Tile[] getSelectedTiles(){
        return this.selectedTiles;
    }

}
