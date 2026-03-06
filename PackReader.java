import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class PackReader {

    static boolean checkPack(int playerNo, File packFile){
        // Check validity of pack
        try(Scanner packScanner = new Scanner(packFile)){
            int quantity = 0;
            while (packScanner.hasNextLine()){
                // Check pack size not too large
                quantity++;
                if (quantity > 8*playerNo){
                    System.out.println("Invalid Pack Size - Pack must not contain more than 8 cards per player");
                    return false;
                }
                
                // Check values are positive integers
                String data = packScanner.nextLine();
                try{
                    int card = Integer.parseInt(data);
                    if (card < 0){
                        System.out.println("Invalid Value - All cards must be positive");
                        return false;
                    }
                }
                catch(NumberFormatException e){
                    System.out.println("Invalid Value - All cards must be integers");
                    return false;
                }

            }
            // Check pack not too small
            if (quantity < 8*playerNo){
                System.out.println("Invalid Pack Size - Pack must contain 8 cards per player");
                return false;
            }
        }
        // Check pack exists
        catch(FileNotFoundException e){
            System.out.println("Pack not found. Please enter valid pack file.");
            return false;
        }
        return true;
    }
    
    static int[] readPack(int playerNo, File packFile){
       // Retreive pack from files

       boolean packValid = checkPack(playerNo, packFile);
       Scanner user = new Scanner(System.in);

       while (packValid == false){
           String fileLocation = "";
           while(fileLocation == ""){
               System.out.print("Pack File Location: ");
               fileLocation = user.nextLine();
               if (fileLocation == ""){
                   System.out.println("You must enter a file location.");
               }
               File newPackFile = new File(fileLocation);
               packFile = newPackFile;
           }
           packValid = checkPack(playerNo, packFile);
        }
        user.close();
    
        // Creates array of correct size
        int[] pack = new int[8*playerNo];

        // Loop through file lines and add card to array
        try(Scanner packScanner = new Scanner(packFile)){
            int i = 0;
            while (packScanner.hasNextLine()){
                String data = packScanner.nextLine();
                int card = Integer.parseInt(data);
                pack[i] = card;
                i++;
            }
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
        }
        return pack;
    }
}