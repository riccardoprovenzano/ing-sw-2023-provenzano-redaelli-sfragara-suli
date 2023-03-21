package Controller;
//observer
//controller  skeleton
import java.util.*;

import Model.Board;
import Model.Player;

import javax.naming.InsufficientResourcesException;

public class Match {
    //attributes
    public final Model.Game model;

    //constructor
    public Match(Model.Game model){
        this.model = model;
    }

    //methods

    //Okay-ish
    public boolean setupPlayer(String nickname){
        Player player = new Player(nickname, false);
        model.addPlayer(player);
        return true;
    }

    public boolean setupMatch(int numberOfPlayer, List<Player> players){

        Board rug = new Board(numberOfPlayer);
         //model.Game match = new Model.Game(rug, players);
        //per ogni player controllo i personal e board goals
    }

    public boolean turn(Move move){
        //gli argomenti sono ricevuti dalla view

        switch (move) {

            case PICKTILES: {
                pickTiles();
            }
            case INSERTTILES:
            {
                insertInShelf();
            }
            case ENDTURN:
            {
                model.advanceTurn();
            }
        }
        return true;
    }

   public boolean pickTiles(int...coord){
        model.popBoard(coord);
        return true;
   }

   public boolean insertShelf(Player ,int ,Model.Tile[] ){
        //show shelf
        //insert tile
   }


}
