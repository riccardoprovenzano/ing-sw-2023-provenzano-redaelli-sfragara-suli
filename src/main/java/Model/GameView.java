package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GameView implements Serializable {
    /*
    Game model;

    public GameView(Game model) {
        this.model = model;

    }

    public Player getTurn() {
        return model.getTurn();
    }

    public List<Player> getPlayers() {
        return model.getPlayers();
    }

    public Shared[] getSharedGoal() {
        return model.getSharedGoal();
    }

    public int numPlayers() {
        return model.numPlayers();
    }

    public boolean lastRound() {
        return model.lastRound();
    }

    public ArrayList<Player> getPlayersShared(int index) { //indice di quale shared stai considerando
        return model.getPlayersShared(index);
    }

    public Player getWinner(){
        return model.getWinner();
    }

    public ArrayList<Integer> getpIndex() {
        return model.getpIndex();
    }

}
