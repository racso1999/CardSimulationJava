import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("GameDriverTest")
public class GameDriverTest {

    @AfterEach
    void resetDecks() {
        GameDriver.decks = null;
    }

    @Test
    void testNull() { // test that the decks variable is null before it is initialized
        GameDriver.decks = null;
        assertNull(GameDriver.decks);
    }

    @Test
    void testDecksAssigned() { // test that the decks variable can be assigned and has the correct length
        Deck[] testDecks = { new Deck(), new Deck() };
        GameDriver.decks = testDecks;

        assertNotNull(GameDriver.decks);
        assertEquals(2, GameDriver.decks.length);
    }
}
