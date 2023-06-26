package Controller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Controller.Match;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

import javax.naming.InsufficientResourcesException;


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
        Assertions.assertFalse(controller.isLocked());
        Assertions.assertTrue(controller.isLocked());

        controller.setupPlayer("Paperino", null);
        Assertions.assertTrue(controller.isGameFull());
        controller.checkStartGame();
        controller.pickTiles(new Coordinate(5,1),'E',2);

        Assertions.assertNull(model.getGameBoard().getTile(5,1));
        Assertions.assertNull(model.getGameBoard().getTile(5,2));

        controller.insertInShelf(0,new int[]{2,1});
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(5,0));
        Assertions.assertNotNull(model.getPlayers().get(0).getPlayerShelf().getTile(4,0));
        Assertions.assertEquals("Paperino", controller.getTurn().getNickname());
    }

    @Test
    void endGame() throws InsufficientResourcesException {
        controller.setupMatch(2);
        controller.setupPlayer("Pippo", null);
        controller.setupPlayer("Paperino", null);
        controller.checkStartGame();
        Shelf s = controller.getTurn().getPlayerShelf();
        Tile[] tiles= new Tile[3];
        for(int i =0; i<3; i++){
            tiles[i] = new Tile(TileType.CAT, null);
        }
        for(int j=0; j< s.COLUMNS -1; j++ ){
            for(int i= 0; i<2; i++){
                s.insert(j, new int[]{1,2,3}, tiles);
            }
        }
        s.insert(s.COLUMNS-1, new int[]{1,2,3}, tiles);
        //player1
        controller.pickTiles(new Coordinate(5,1),'E',2);
        controller.insertInShelf(s.COLUMNS -1, new int[]{1,2});
        //player2
        controller.advanceTurn();
        //player1: full shelf
        controller.pickTiles(new Coordinate(4,1),'E',1);
        controller.insertInShelf(s.COLUMNS -1, new int[]{1});
        //player2: last round -> endGame
        controller.pickTiles(new Coordinate(1,3),'E',1);
        controller.insertInShelf(s.COLUMNS -1, new int[]{1});
    }

}