/*package Controller;

import Model.CommonGoals.Coordinate;
import Model.Game;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.rmi.RemoteException;


class MatchTest {

    Match controller;
    Game model;

    @BeforeEach
    void setUp() {
        model = new Game();
        controller = new Match(model);

    }

    @Test
    void setupMatch() throws Exception {
        controller.setupMatch(2);
        //controller.setupPlayer("Pippo");
        //controller.setupPlayer("Paperino");
        controller.pickTiles(new Coordinate(5,1),'E',2);

        Assertions.assertEquals("Pippo", model.getPlayers().get(0).getNickname());
        Assertions.assertEquals("Pippo", model.getTurn().getNickname());
        Assertions.assertEquals("Paperino", model.getPlayers().get(1).getNickname());

        Assertions.assertEquals(2, model.numPlayers());

        Assertions.assertNull(model.getGameBoard().getTile(5,1));
        Assertions.assertNull(model.getGameBoard().getTile(5,2));

        controller.insertInShelf(0,new int[]{2,1});
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(5,0));
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(4,0));
        Assertions.assertEquals("Paperino", model.getTurn().getNickname());
    }

}*/