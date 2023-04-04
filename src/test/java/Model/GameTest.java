package Model;

import org.junit.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class GameTest {
    Board gameboard;
    Game game;

    @Before
    public void setUp() throws Exception {
        List<Player> players = new ArrayList<Player>();
        players.add(new Player("pippo",0));
        players.add(new Player("pluto", 0));
        players.add(new Player("paperino", 0));
        gameboard = new Board(players.size());
        //game = new Game(gameboard, players);
    }

    @Test
    public void advanceTurn() {
        game.advanceTurn();
        assertTrue(game.getTurn().getNickname().equals("paperino"));
    }

    @Test
    public void testTurn() {
        assertTrue(game.getTurn().getNickname().equals("pluto"));
    }
}
