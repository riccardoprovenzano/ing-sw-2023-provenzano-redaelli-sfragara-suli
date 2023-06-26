package softeng_gc10_My_Shelfie.Model.ModelView;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Model.Player;

import static org.junit.jupiter.api.Assertions.*;

class GameViewTest {

    GameView gameView;
    @Test
    void getPlayerInTurn() {
        Game game= new Game();
        game.setTurn(new Player("Pippo", 1));
        gameView = new GameView(game);
        Assertions.assertEquals("Pippo", gameView.getPlayerInTurn());
    }

    @Test
    void getSelectedTiles() {
        Game game = new Game();
        game.createGame(2);
        game.setTurn(new Player("Pippo", 1));
        game.popBoard(new Coordinate(1,3),'N', 1);
        gameView = new GameView(game);
        Assertions.assertEquals(1, gameView.getSelectedTiles().length);
    }
}