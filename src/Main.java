//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        while (true) {
            String playerChoice = GameLogic.getPlayerChoice();
            String computerChoice = GameLogic.getComputerChoice();
            if (GameLogic.checkDraw(playerChoice, computerChoice)) {
                System.out.println("It's a draw!");
            } else if (GameLogic.checkWin(playerChoice, computerChoice)) {
                System.out.println("Player Won!");
            } else {
                System.out.println("Computer Won!");
            }
            //exit game
        }
    }
}