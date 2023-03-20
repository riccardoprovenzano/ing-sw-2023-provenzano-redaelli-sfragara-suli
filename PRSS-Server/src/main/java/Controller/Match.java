package Controller;
//observer
//controller  skeleton
import java.util.*;

import Model.Board;
import Model.Player;

public class Match {

    public boolean setupPlayer(String nickname){

    }

    public boolean setupMatch(int numberOfPlayer, List<Player> players){
        Model.Board rug = new Board(numberOfPlayer);
        Model.Game match = new Model.Game(rug, players);

        //per ogni player controllo i personal e board goals
    }

    public boolean turn(){

    }

   public boolean pickTiles(int..coord){
        //show board
        //calls pop()
   }

   public boolean insertShelf(Player ,int ,Model.Tile[] ){
        //show shelf
        //insert tile
   }

   public


}
