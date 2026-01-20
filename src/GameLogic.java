import java.util.Random;
import java.util.Scanner;

public class GameLogic {
    public static String[] symbols = {"Rock", "Paper", "Scissors"};
    public static final int WIN = 1;
    public static final int LOOSE = 2;
    public static final int DRAW = 0;

    public static String getComputerChoice() {
        String choice = "";
        Random random = new Random();
        int index = random.nextInt(3);
        choice = symbols[index];
        return choice;
    }

    public static String getPlayerChoice() {
        String choice = "";
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose Rock (r), Paper (p), Scissors (s)");
        String playerChoice = scanner.nextLine();
        switch(playerChoice) {
            case "r":
                choice = "Rock";
                break;
            case "p":
                choice = "Paper";
                break;
            case "s":
                choice =  "Scissors";
                break;
            default:
                System.out.println("Incorrect choice!");
                break;
        }
        return choice;
    }

    public static boolean checkDraw(String playerOne, String playerTwo) {
        return playerOne.equals(playerTwo);
    }

    public static boolean checkWin(String playerOne, String playerTwo) {
        return (playerOne.equals("Rock") && playerTwo.equals("Scissors")) ||
            (playerOne.equals("Paper") && playerTwo.equals("Rock")) ||
            (playerOne.equals("Scissors") && playerTwo.equals("Paper"));
    }
}
