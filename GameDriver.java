import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GameDriver {
    public static Deck[] decks;
    public static void main(String[] args){

        // Set up scanner for user input
        Scanner user = new Scanner(System.in);

        // Get number of players from user
        int playerNo = -1;
        while(playerNo < 2){
            try{
                System.out.print("Number of Players: ");
                playerNo = user.nextInt();
                if (playerNo < 2){
                    System.out.println("Player count must be an integer of 2 or more.");
                }
            }
            catch(InputMismatchException e){
                playerNo = 1;
                System.out.println("Invalid Input. Please enter an integer of 2 or higher.");
                user.next();
            }
        }

        System.out.println(playerNo);

        // Get file location from user
        String fileLocation = "";
        while(fileLocation == ""){
            System.out.print("Pack File Location: ");
            fileLocation = user.nextLine();
            if (fileLocation == ""){
                System.out.println("You must enter a file location.");
            }
        }
        
        System.out.println(fileLocation);
        File packFile = new File(fileLocation);
        int[] pack = PackReader.readPack(playerNo, packFile);

        // for (int i = 0; i < pack.length; i++){
        //     System.out.println(pack[i]);
        // }

        // Shuffle the pack
        Random rand = new Random();

        for (int i = pack.length - 1; i > 0; i--) {
            int randomIndex = rand.nextInt(i + 1);
            int temp = pack[randomIndex];
            pack[randomIndex] = pack[i];
            pack[i] = temp;
        }

        for (int i = 0; i < pack.length; i++){
            System.out.println(pack[i]);
        }

        // Initialise decks
        decks = new Deck[playerNo];

        for (int i = 0; i < playerNo; i++){
            decks[i] = new Deck();
            for (int j = 0; j < 4; j++){
                decks[i].enqueue(pack[j+4*i]);
            }
        }

        for (int i = 0; i < decks.length; i++){
            decks[i].printDeck();
        }
        System.out.println("");

        // Initialise players
        Player[] players = new Player[playerNo];

        for (int i = 0; i < playerNo; i++){
            int[] hand = new int[4];
            for (int j = 0; j < 4; j++){
                hand[j] = pack[j+4*i+4*playerNo];
            }
            players[i] = new Player(i+1, hand, decks);
        }

        for (int i = 0; i < players.length; i++){
            System.out.print(players[i].getPlayerID() + ": ");
            for (int j = 0; j < players[i].getHand().length; j++){
                System.out.print(players[i].getHand()[j]+ ",");
            }
            System.out.println("");
        }

        for (int i = 0; i < players.length; i++){
            players[i].start();
        }

        // Wait till player 1 has exited
        try{
            players[0].join();
        }
        catch(InterruptedException e){
            ;
        }

        FileWriter[] playerFiles = new FileWriter[playerNo];
        FileWriter[] deckFiles = new FileWriter[playerNo];

        for (int i = 0; i < playerNo; i++){
            try{
                playerFiles[i] = new FileWriter("Output Files//Player" + players[i].getPlayerID() + ".txt");
                playerFiles[i].write(players[i].fileOutput);
                playerFiles[i].close();
                System.out.println("File: Player" + players[i].getPlayerID() +".txt created");
            }
            catch(IOException e){
                System.out.println("An error occured when creating a new file.");
                e.printStackTrace();
            }
        }

        for (int i = 0; i < playerNo; i++){
            try{
                deckFiles[i] = new FileWriter("Output Files//Deck" + i + ".txt");
                String deckOutput = "Deck" + i + " contents: " + decks[i].cards;
                deckFiles[i].write(deckOutput);
                deckFiles[i].close();
                System.out.println("File: Deck" + i + ".txt created");
            }
            catch(IOException e){
                System.out.println("An error occured when creating a new file.");
                e.printStackTrace();
            }
        }
        
        // Closes user input scanner to free up system storage
        user.close();
    }
}
