import java.util.*;

// Main class
public class NumberGuessingGame {
   static Scanner sc = new Scanner(System.in);

   public static void main(String[] args) {
       int totalScore = 0 ;
       int rounds = 0 ;
       System.out.println("===NUMBER GUESSING GAME===");
       while(true){
           rounds++;
           int score = playGame();
           totalScore += score;

           System.out.println("Round Score: " + score);
           System.out.println("Total Score: " + totalScore);
           System.out.println("\nplay again?  (yes/no): ");

           String choice = sc.next();
           if(!choice.equalsIgnoreCase("yes")){
            break;
           }

        }
        System.out.println("\nGame Over!");
        System.out.println("Total Rounds Played: " + rounds);
        System.out.println("Final Score: " + totalScore);

    } 
    static int playGame(){
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;

        int attempts = 0;
        int maxAttempts = 4;
        System.out.println("\nGuess a number between 1 and 100");
        System.out.println("You have" + maxAttempts + "attempts");

        while(attempts < maxAttempts){
            System.out.print("Enter your guess: ");

            int guess = sc.nextInt();
            attempts++;

            if(guess == number){
                System.out.println("Correct Guess!");
                return (maxAttempts - attempts + 1) * 10;

            }
            else if(guess < number){
                System.out.println("Too Low!");

            }
            else{
                System.out.println("Too High!");
            }
        }
        System.out.println("Out of attempts! Number was: " + number);
        return 0;
    }
}