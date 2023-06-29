package Model;

import org.junit.*;
import org.junit.jupiter.api.Assertions;
import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.Coordinate;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Shared;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GameTest {
    Game game;

    @Before
    public void setUp() throws Exception {
        game = new Game();
        game.addPlayer(new Player("Pluto", 0));
        game.addPlayer(new Player("Jupiter", 0));
        game.addPlayer(new Player("Neptune", 0));
        game.createGame(game.getPlayers().size());
        game.setTurn(game.getPlayers().get(0));

    }
    @Test
    public void endGame() {
        int[] points = {12,23,34};
        int i = 0;
        for(Player p: game.getPlayers()){
            p.addPoints(points[i]);
            i++;
        }
        game.endGame();

        HashMap<String,Integer> classificationTest = new HashMap<>();
        classificationTest.put("Pluto",12);
        classificationTest.put("Jupiter",23);
        classificationTest.put("Neptune",34);

        Assertions.assertEquals(classificationTest,game.getClassification());

        Assertions.assertFalse(game.lastRound());
        game.setLastRound();
        Assertions.assertTrue(game.lastRound());
    }

    @Test
    public void testChat(){
        int oldChat = game.getChat().length();
        game.receiveChatMessage("Hi there","Neptune","Jupiter");
        Assertions.assertEquals(oldChat+39,game.getChat().length());

        oldChat = game.getChat().length();
        game.receiveChatMessage("Let's play","Neptune",null);
        Assertions.assertEquals(oldChat+29,game.getChat().length());
    }

    @Test
    public void checkBoard() {
        game.sendBoard();
        Board board = game.getGameBoard();
        int tilesPlaced = 0;
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board.getTile(i,j) != null && board.getTile(i,j).isSettable())
                    tilesPlaced++;
            }
        }
        Assertions.assertEquals(37,tilesPlaced);

        List<Tile> tilesFromBoard = new ArrayList<>();
        tilesFromBoard.add(board.getTile(0,3));
        tilesFromBoard.add(board.getTile(1,3));
        game.popBoard(new Coordinate(0,3),'S',2);
        Assertions.assertEquals(tilesFromBoard.get(0).getType(),game.getSelectedTile()[0].getType());
        Assertions.assertEquals(tilesFromBoard.get(1).getType(),game.getSelectedTile()[1].getType());

        game.popBoard(new Coordinate(2,3),'S',4);

        tilesPlaced = 0;
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board.getTile(i,j) != null && board.getTile(i,j).isSettable())
                    tilesPlaced++;
            }
        }
        Assertions.assertEquals(35,tilesPlaced);
        Token t = new Token(1,"endPoint","");
        game.setEndPoint(t);
        Assertions.assertEquals(t,game.getTurn().getPlayerShelf().getEndPoint());
    }

    @Test
    public void testShared(){
        game.sendShared();
        game.sendToken();
        List<Shared> sharedList = new ArrayList<>(game.getSharedGoal().keySet());
        ArrayList<Player> players = new ArrayList<>();
        for(Shared sh: sharedList){
            Assertions.assertEquals(players,game.getPlayersShared(sh));
        }
        game.addPlayersShared(game.getPlayers().get(2),sharedList.get(0));
        players.add(game.getPlayers().get(2));
        Assertions.assertEquals("Neptune",game.getPlayers().get(2).getNickname());
        Assertions.assertEquals(players,game.getPlayersShared(sharedList.get(0)));
    }

    @Test
    public void testPersonal(){
        game.sendPersonalPoints(game.getPlayers().get(0));
        game.sendPersonalGoal();

        game.setPIndex(4);
        game.setPIndex(7);
        game.setPIndex(12);

        Assertions.assertEquals(3,game.getPIndex().size());
    }

    @Test
    public void testShelf() {
        game.sendShelves();
        game.popBoard(new Coordinate(0,3),'S',2);
        game.insertInShelf(0,new int[]{2,1},game.getPlayers().get(2));
        Assertions.assertEquals(game.getSelectedTile()[0],game.getPlayers().get(2).getPlayerShelf().getTile(4,0));
        Assertions.assertEquals(game.getSelectedTile()[1],game.getPlayers().get(2).getPlayerShelf().getTile(5,0));
        game.popBoard(new Coordinate(2,2),'E',2);
        game.insertInShelf(5,new int[]{2,1},game.getPlayers().get(2));
        game.insertInShelf(0,new int[]{2,1},game.getPlayers().get(2));
        game.popBoard(new Coordinate(2,2),'E',30);
    }

    @Test
    public void testTurn() {
        game.setTurn(game.advanceTurn());
        Assertions.assertEquals("Jupiter", game.getTurn().getNickname());
        game.setTurn(game.advanceTurn());
        Assertions.assertEquals("Neptune", game.getTurn().getNickname());
        game.setTurn(game.advanceTurn());
        Assertions.assertEquals("Pluto", game.getTurn().getNickname());
        Assertions.assertEquals("Pluto", game.getTurn().getNickname());
    }
}
