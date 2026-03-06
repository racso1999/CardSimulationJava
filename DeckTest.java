import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("DeckTest")
public class DeckTest {

    @Test
    void testEnqueue() { // test that cards are enqueued in the correct order and that the size of the deck is updated correctly
        Deck deck = new Deck();

        deck.enqueue(14);
        deck.enqueue(8);
        deck.enqueue(21);
        deck.enqueue(2);

        assertEquals(4, deck.cards.size());
        assertEquals(14, deck.cards.get(0));
        assertEquals(8, deck.cards.get(1));
        assertEquals(21, deck.cards.get(2));
        assertEquals(2, deck.cards.get(3));
    }

    @Test
    void testDequeueMultiple() { // test that cards are dequeued in the correct order and that the size of the deck is updated correctly
        Deck deck = new Deck();

        deck.enqueue(14);
        deck.enqueue(8);
        deck.enqueue(21);
        deck.enqueue(2);

        assertEquals(14, deck.dequeue());
        assertEquals(8, deck.dequeue());
        assertEquals(21, deck.dequeue());
        assertEquals(2, deck.dequeue());
        assertTrue(deck.cards.isEmpty());
    }

    @Test
    void testDequeueSingle() { // test that a single card can be enqueued and dequeued correctly and that the deck is empty afterwards
        Deck deck = new Deck();

        deck.enqueue(31);

        assertEquals(31, deck.dequeue());
        assertTrue(deck.cards.isEmpty());
    }

    @Test
    void testEnqueueDuplicates() { // test that duplicate cards can be enqueued and dequeued correctly
        Deck deck = new Deck();

        deck.enqueue(12);
        deck.enqueue(12);
        deck.enqueue(12);

        assertEquals(12, deck.dequeue());
        assertEquals(12, deck.dequeue());
        assertEquals(12, deck.dequeue());
        assertTrue(deck.cards.isEmpty());
    }

    @Test
    void testFIFO() { // test that the deck follows the FIFO (First In, First Out) principle
        Deck deck = new Deck();

        deck.enqueue(9);
        deck.enqueue(11);
        assertEquals(9, deck.dequeue());

        deck.enqueue(4);

        assertEquals(11, deck.dequeue());
        assertEquals(4, deck.dequeue());
        assertTrue(deck.cards.isEmpty());
    }

    @Test
    void testCapacity() { // test that the deck can handle a large number of cards and that they are dequeued in the correct order
        Deck deck = new Deck();

        for (int i = 0; i < 1000; i++) {
            deck.enqueue(i);
        }

        for (int i = 0; i < 1000; i++) {
            assertEquals(i, deck.dequeue());
        }

        assertTrue(deck.cards.isEmpty());
    }
}
