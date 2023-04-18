package Model;


import java.io.Serializable;
import java.rmi.RemoteException;

public class GameView implements Serializable {
    Game model;
    String turnNickname;
    Token tokenInGame;
    Tile[] selectedTiles;

    public GameView(Game model) throws RemoteException {
        super();
        this.model = model;
        this.turnNickname = model.getTurn().getNickname();
        this.tokenInGame = model.getGameToken();
        this.selectedTiles = new Tile[model.getSelectedTile().length];
        for (int i=0; i<model.getSelectedTile().length; i++){
            this.selectedTiles[i]= model.getSelectedTile()[i];
        }

    }

    public String getPlayerInTurn(){
        return this.turnNickname;
    }

    public Token getTokenInGame(){
        return this.tokenInGame;
    }

    public Tile[] getSelectedTiles(){
        return this.selectedTiles;
    }

}
