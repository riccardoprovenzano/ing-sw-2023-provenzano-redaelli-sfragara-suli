package Model;


public class GameView{
    Game model;

    public GameView(Game model) {
        this.model = model;

    }

    public Player getTurn() {
        return model.getTurn();
    }

    public Token getToken(){
        return model.getGameToken();
    }

    public Tile[] getSelectedTiles(){
        return model.getSelectedTile();
    }


}
