package softeng_gc10_My_Shelfie.Model.ModelView;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.Bag;
import softeng_gc10_My_Shelfie.Model.Board;

import static org.junit.jupiter.api.Assertions.*;

class BoardViewTest {

    BoardView boardView;
    @Test
    void getMatrix() {
        Board board = new Board(2);
        board.setBag(new Bag());
        board.refill();
        boardView = new BoardView(board);
        Assertions.assertTrue(boardView.getMatrix()[1][3].isSettable());
    }

    @Test
    void getEndPoint() {
        boardView = new BoardView(new Board(3));
        Assertions.assertEquals(1, boardView.getEndPoint().getPoint());
    }
}