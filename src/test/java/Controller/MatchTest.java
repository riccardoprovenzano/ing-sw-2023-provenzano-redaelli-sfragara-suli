package Controller;

import Model.Game;
import Network.CreateLobby;
import Network.RequestPickTiles;
import Network.StringMessage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class MatchTest {

    Match controller;
    Game model;
    CreateLobby setupMatch;
    StringMessage setupPlayer1, setupPlayer2;
    RequestPickTiles pickTiles;
    int [] picked;

    @BeforeEach
    void setUp(){
        model = new Game();
        controller = new Match(model);
        setupMatch = new CreateLobby(Events.INSERT_NUM_PLAYERS, 2);
        setupPlayer1 = new StringMessage(Events.INSERT_NICKNAME, "Pippo");
        setupPlayer2 = new StringMessage(Events.INSERT_NICKNAME, "Paperino");
        picked = new int[4];
        picked[0]=5;
        picked[1]=1;
        picked[2]=5;
        picked[3]=2;
        pickTiles = new RequestPickTiles(Events.PICK_TILES,picked);
    }

    @Test
    void setupMatch() throws Exception {
        controller.update(setupMatch);
        controller.update(setupPlayer1);
        controller.update(setupPlayer2);
        Assertions.assertEquals("Pippo", model.getPlayers().get(0).getNickname());
        Assertions.assertEquals("Pippo", model.getTurn().getNickname());
        Assertions.assertEquals("Paperino", model.getPlayers().get(1).getNickname());

        Assertions.assertEquals(2, model.numPlayers());
        model.getBoard().printStatus();
        controller.update(pickTiles);
        Assertions.assertNull(model.getBoard().getTile(5,1));
        Assertions.assertNull(model.getBoard().getTile(5,2));
    }

}