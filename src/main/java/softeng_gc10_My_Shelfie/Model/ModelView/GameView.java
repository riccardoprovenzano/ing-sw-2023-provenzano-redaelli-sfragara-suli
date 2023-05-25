package softeng_gc10_My_Shelfie.Model.ModelView;

import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Model.Tile;

import java.io.Serializable;

public class GameView implements Serializable {
    private String turnNickname;
    private Tile[] selectedTiles;

    public GameView(Game model) {
        this.turnNickname = model.getTurn().getNickname();
        if(model.getSelectedTile() != null) {
            this.selectedTiles = new Tile[model.getSelectedTile().length];
            for (int i = 0; i < model.getSelectedTile().length; i++) {
                this.selectedTiles[i] = model.getSelectedTile()[i];
            }
        }
    }

    public String getPlayerInTurn(){
        return this.turnNickname;
    }
    public Tile[] getSelectedTiles(){
        return this.selectedTiles;
    }

}
