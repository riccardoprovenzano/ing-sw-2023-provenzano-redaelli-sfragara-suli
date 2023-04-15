package Model;


public class GameView{
    Game model;
    Player turn;
    Token tokenInGame;
    Tile[] selectedTiles;

    public GameView(Game model) {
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
