package Model;

import org.junit.*;
import org.junit.jupiter.api.Assertions;
import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Model.Player;


import java.rmi.RemoteException;

import static org.junit.Assert.*;

public class GameTest {
    Game game;

    @Before
    public void setUp() throws Exception {
        game = new Game();
        game.addPlayer(new Player("pluto", 0));
        game.addPlayer(new Player("topolino", 0));
        game.addPlayer(new Player("paperino", 0));
        game.createGame(game.getPlayers().size());
        game.setTurn(game.getPlayers().get(0));
    }

    @Test
    public void advanceTurn() throws RemoteException {
        game.setTurn(game.advanceTurn());
        assertEquals("topolino", game.getTurn().getNickname());
        game.setTurn(game.advanceTurn());
        assertEquals("paperino", game.getTurn().getNickname());
        game.setTurn(game.advanceTurn());
        assertEquals("pluto", game.getTurn().getNickname());
    }

    @Test
    public void testTurn() {
        assertEquals("pluto", game.getTurn().getNickname());
    }

}
