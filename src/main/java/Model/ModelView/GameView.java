package Model.ModelView;


import Model.*;

import java.io.Serializable;
import java.rmi.RemoteException;

public class GameView implements Serializable {
    String turnNickname;
    Token tokenInGame;
    Tile[] selectedTiles;
    String[] sharedInformation;

    public GameView(Game model) {
        this.turnNickname = model.getTurn().getNickname();
        this.tokenInGame = model.getGameToken();

        if(model.getSelectedTile() != null) {
            this.selectedTiles = new Tile[model.getSelectedTile().length];
            for (int i = 0; i < model.getSelectedTile().length; i++) {
                this.selectedTiles[i] = model.getSelectedTile()[i];
            }
        }
        int i=0;
        this.sharedInformation = new String[2];
        for(Shared s : model.getSharedGoal().keySet()){
            this.sharedInformation[i] = s.getName() +':'+ s.getDescription();
            i++;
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

    public String[] getSharedInformation(){
        return this.sharedInformation;
    }

}
