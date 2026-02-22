import java.util.Scanner;

public class HumanPlayer implements Players {
    public int symbol;
    Scanner scanner = new Scanner(System.in);

    HumanPlayer(int symbol) {
        assert symbol == 1 || symbol == -1 : "Symbol must be +1 or -1";
        this.symbol = symbol;
    }
 
    public int turn() {
        return this.symbol; 
    }

    public int chooseMove(TTT game) {

        while (true) {
            int move = scanner.nextInt() - 1; // Convert to 0-8 range

            if (move >= 0 && move <= 8 && game.get(move) == 0) {
            return move;
            } 
        
            System.out.println("Invalid move. Please try again.");
            System.out.print("> ");
        }
       
    }

}