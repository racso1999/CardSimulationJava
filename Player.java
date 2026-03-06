import java.util.Random;

public class Player extends Thread
{
    private int playerID;
    private int[] hand = new int[4];
    static public boolean win = false;
    public String fileOutput;
    static int winner;

    public Player(int playerID, int[] hand, Deck[] decks){
        this.playerID = playerID;
        this.hand = hand;
    }

    // Access the player's ID
    public int getPlayerID(){
        return this.playerID;
    }
    
    // Access the player's hand
    public int[] getHand(){
        return this.hand;
    }

    // Check the win scenario
    private boolean checkWin(){
        for (int i = 1; i < 4; i++){
            if (this.hand[i] != this.hand[0]){
                return false;
            }
        }
        return true;
    }

    // Select a card to be discarded and return its index
    public int chooseCard(){
        Random rand = new Random();
        int randInt = rand.nextInt(3);
        randInt++;
        int i = 0;
        int selectedIndex = 0;
        while (randInt > 0){
            if (this.hand[i%4] != this.playerID){
                selectedIndex = i%4;
                randInt--;
            }
            i++;
        }
        // System.out.println(playerID + ": is changing " + this.hand[selectedIndex] + " at position " + selectedIndex);
        return selectedIndex;
    }
    
    // Run player thread
    @Override
    public void run() {
        System.out.println("Player " + playerID + " thread started.");
        fileOutput = "Player " + playerID + " initial hand ";
        for (int i = 0; i < 4; i++){
                    fileOutput += this.hand[i] + " ";
                }
        fileOutput += "\n";
        if(win != true){
            win = this.checkWin();
        }
        while (win == false){
            // Check if left deck is empty
            if (!GameDriver.decks[playerID-1].cards.isEmpty()){
                int selectedCard = this.chooseCard();
                synchronized(this){
                    // Discard to right
                    fileOutput += "Player " + playerID + ": discards a " + this.hand[selectedCard] + " to Deck " + playerID%GameDriver.decks.length + "\n";
                    GameDriver.decks[playerID % GameDriver.decks.length].enqueue(this.hand[selectedCard]);
                    // Pick up from left
                    this.hand[selectedCard] = GameDriver.decks[playerID-1].dequeue();
                    int leftDeck = playerID-1;
                    fileOutput += "Player " + playerID + ": draws a " + this.hand[selectedCard] + " from Deck " + leftDeck + "\n";
                }
            }
            else{
                try{
                    Thread.sleep(5);
                    // System.out.println("Player " + playerID + " has slept");
                }
                catch (InterruptedException e){
                    ;
                }
            }
            // System.out.print(playerID + ": ");
            // for (int i = 0; i < 4; i++){
            //     System.out.print(this.hand[i] + ", ");
            // }
            // System.out.println("");

            // Only if no one has one should players check and update the win scenario
            if (win != true){
                win = this.checkWin();
            }
        }
        if (this.checkWin() == true){
            winner = this.playerID;
            System.out.println(playerID + " has won with\n" + this.hand[0] + ", " + this.hand[1] + ", " + this.hand[2] + ", " + this.hand[3]);
            fileOutput += "Player " + playerID + " wins\n";
        }
        else{
            fileOutput += "Player " + winner + " has informed player " + playerID + " that player " + winner + " has won\n";
        }
        fileOutput += "Player " + playerID + " exits\nPlayer " + playerID + " final hand: ";
        for (int i = 0; i < 4; i++){
            fileOutput += this.hand[i] + " ";
        }
        // System.out.println("Player " + playerID + " has exited");
    }
}