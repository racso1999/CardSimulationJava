import java.util.LinkedList;

public class Deck {

    public LinkedList<Integer> cards;
    // constructor
    public Deck() {
        cards = new LinkedList<>();
    }
    // Queue - add to back
    public void enqueue(int card) {
        cards.addLast(card);
    }
    // Dequeue - take from front
    public int dequeue() {
        // Player checks if empty
        return cards.removeFirst();
    }
    public void printDeck() {
        System.out.println("Deck contents: " + cards);
    }


    // // Test runner
    // public static void main(String[] args) {
    //     Deck deck = new Deck();

    //     deck.enqueue(10);
    //     deck.enqueue(3);
    //     deck.enqueue(5);
    //     deck.enqueue(7);
    //     System.out.println(deck.dequeue());

    //     deck.printDeck();

    // }

}