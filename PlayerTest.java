import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("PlayerTest")
public class PlayerTest {

    @Test
    void testConstructor() { // test that the constructor correctly initializes the player's ID and hand
        Deck[] decks = { new Deck(), new Deck() };
        int[] hand = { 1, 2, 3, 4 };
        Player player = new Player(1, hand, decks);

        assertEquals(1, player.getPlayerID());
        assertArrayEquals(hand, player.getHand());
    }

    @Test
    void testPreferredCard() { // test that the player never selects a card with the same value as their player ID
        Deck[] decks = { new Deck(), new Deck() };
        int[] hand = { 1, 1, 9, 1 };
        Player player = new Player(1, hand, decks);

        int selectedIndex = player.chooseCard();

        assertEquals(2, selectedIndex);
        assertNotEquals(player.getPlayerID(), player.getHand()[selectedIndex]);
    }
}
