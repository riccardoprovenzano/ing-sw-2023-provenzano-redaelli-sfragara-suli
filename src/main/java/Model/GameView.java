package Model;


public class GameView{
    Game model;

    public GameView(Game model) {
        this.model = model;

    }

    public Player getTurn() {
        return model.getTurn();
    }



}
