package Model;
//observable

import java.util.*;

public class Game {
    public final int MAX_PLAYERS = 4;
    private List<Player> players;
    private Board gameBoard;
    private Player turn;
    private final Shared[] allCGoal;
    private final Shared[] cGoal;

    public Game(Board gameBoard, List<Player> players){
        this.gameBoard = gameBoard;
        this.players = players;
        for(int i=0; i<players.size(); i++){
            if(players.get(i).getFirstPlayer()){
                turn = players.get(i);
                break;
            }
        }
        cGoal = new Shared[2];
        allCGoal = new Shared[9]; //da verificare che siano 9
        allCGoal[0] = new CornersPattern();
        allCGoal[1] = new DiagonalPattern();
        allCGoal[2] = new EightTilesPattern();
        allCGoal[3] = new ScalePattern();
        allCGoal[4] = new SquarePattern();
        allCGoal[5] = new VerticalHorizontalPattern(2);
        allCGoal[6] = new VerticalHorizontalPattern(4);
        //cGoal[7] = ;
        //cGoal[8] = ;
        int index1 = (int) (Math.random() * cGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * cGoal.length);
        }while(index1 != index2);
        cGoal[0] = allCGoal[index1];
        cGoal[1] = allCGoal[index2];

    }
    public Player getTurn() {
        return turn;
    }



    public void popBoard(int...coord){

        this.gameBoard.pop(coord);
    }

    public Shared getFirstOne(){
        return this.cGoal[0];
    }

    public Shared getSecondOne(){
        return this.cGoal[1];
    }
    public void advanceTurn(){
        //se è l'ultimo giocatore della lista ricomincio dal primo
        if(players.indexOf(getTurn()) == numPlayers()-1)
            turn = players.get(0);
        else
            turn = players.get(players.indexOf(getTurn())+1);
    }
    public int numPlayers() {
        return players.size();
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }
    public void update() {

    }
}
