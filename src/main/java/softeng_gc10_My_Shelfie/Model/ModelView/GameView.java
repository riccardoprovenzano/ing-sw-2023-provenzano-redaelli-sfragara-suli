package softeng_gc10_My_Shelfie.Model.ModelView;

import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Model.Tile;

import java.io.Serializable;

/**
 * Class that gets a smaller and immutable version of its corresponding class
 * In this case the class Game
 */

public class GameView implements Serializable {
    private final String turnNickname;
    private Tile[] selectedTiles;

    /**
     * Constructor GameView creates a new GameView instance.
     * @param model object game
     */
    public GameView(Game model) {
        this.turnNickname = model.getTurn().getNickname();
        if(model.getSelectedTile() != null) {
            this.selectedTiles = new Tile[model.getSelectedTile().length];
            for (int i = 0; i < model.getSelectedTile().length; i++) {
                this.selectedTiles[i] = model.getSelectedTile()[i];
            }
        }
    }

    /**
     * @return player in turn's nickname
     */
    public String getPlayerInTurn(){
        return this.turnNickname;
    }

    /**
     * @return array of selected tiles from the board
     */
    public Tile[] getSelectedTiles(){
        return this.selectedTiles;
    }

}
