package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.Token;

import static org.junit.jupiter.api.Assertions.*;

class TokenTest {

    Token token = new Token(2, "shared",null);

    @Test
    public void getPoint() {
        Assertions.assertEquals(2, token.getPoint());
        Assertions.assertEquals("shared", token.getTokenType());
        assertNull(token.getImage());
    }
}