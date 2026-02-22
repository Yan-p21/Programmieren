public class Game {
    public static void main(String[] args) {
        TTT game = new TTT();
        HumanPlayer X = new HumanPlayer(1);
        AIPlayer O = new AIPlayer(-1);

        System.out.println("Welcome to Tic-Tac-Toe!");
        //game.turn = p1.turn();
        
        while (true) {
            System.out.println("Current board:");
            System.out.println(game); // print the current board
            if (game.turn == X.turn()) {
                System.out.println("Your turn.");
                System.out.println("Please enter your move (1-9): ");
                System.out.print("> ");
            } else {
                System.out.println("AI is thinking...");
            }

            if (game.turn == X.turn()) {
                game.makeMove(X.chooseMove(game)); // Human move
            } else {
                int aiMove = O.chooseMove(game); // AI move
                System.out.println("AI chooses position: " + (aiMove + 1));
                game.makeMove(aiMove);
            }
             
            // Check for win or draw
            if (game.threeInARow() != 0) {
                System.out.println("|");
                if (game.threeInARow() == X.turn()) {
                     System.out.println("Congratulations!! You win!");
                } else {
                        System.out.println("AI wins! Better luck next time.");
                }
                System.out.println(game);
                break;
            }     
            else if (game.isGameOver()) {
                System.out.println("|");
                System.out.println("It's a draw!");
                System.out.println(game);
                break;
            } 
        } 
       
    }
}