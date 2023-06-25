package Controller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Controller.Match;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.Game;



class MatchTest {

    Match controller;
    Game model;

    @BeforeEach
    void setUp() {
        model = new Game();
        controller = new Match(model);

    }

    @Test
    void setupMatch() {
        Assertions.assertFalse(controller.isGameCreated());

        controller.setupMatch(2);
        Assertions.assertTrue(controller.areYouFirst("Pippo"));
        Assertions.assertTrue(controller.isGameCreated());

        Assertions.assertEquals(2, controller.getNumberOfPlayers());
        controller.setupPlayer("Pippo", null);
        Assertions.assertTrue(controller.checkExistingPlayer("Pippo"));
        Assertions.assertFalse(controller.checkExistingPlayer("Paperino"));
        Assertions.assertTrue(controller.areYouFirst("Pippo"));
        Assertions.assertFalse(controller.setupPlayer("Pippo", null));


        controller.setupPlayer("Paperino", null);
        controller.checkStartGame();
        controller.pickTiles(new Coordinate(5,1),'E',2);

        Assertions.assertNull(model.getGameBoard().getTile(5,1));
        Assertions.assertNull(model.getGameBoard().getTile(5,2));

        controller.insertInShelf(0,new int[]{2,1});
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(5,0));
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(4,0));
        Assertions.assertEquals("Paperino", controller.getTurn().getNickname());
    }

}