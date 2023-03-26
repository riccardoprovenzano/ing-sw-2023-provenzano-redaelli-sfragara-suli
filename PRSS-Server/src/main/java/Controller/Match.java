/*
package Controller;

import java.util.*;

import Model.Board;
import Model.Player;

import javax.naming.InsufficientResourcesException;

public class Match {
    //attributes
    public final Model.Game model;

    //constructor
    public Match(Model.Game model) {
        this.model = model;
    }

    //methods

    //Okay-ish
    public boolean setupPlayer(String nickname) {
        Player player = new Player(nickname, false);
        model.addPlayer(player);
        return true;
    }


    public boolean setupMatch(int numberOfPlayer, List<Player> players) {

        Board rug = new Board(numberOfPlayer);
        //model.Game match = new Model.Game(rug, players);
        //per ogni player controllo i personal e board goals

        return true;
    }

    public boolean turn(Player pTurn) {
        //fa cose
        //fa altre cose
        //fa ancora cose
        //cose fa
        // :D
    }

    public boolean pickTiles(int... coord) {
        model.popBoard(coord);
        return true;
    }

    public boolean insertInShelf(int column, Model.Tile[] toBeInserted) throws InsufficientResourcesException {
        model.getTurn().getPlayerShelf().insert(column, toBeInserted);
        model.getFirstOne().checkPattern(model.getTurn().getPlayerShelf());
        return true;
    }


}
*/