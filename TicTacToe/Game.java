public class Game {
    public static void main(String[] args) {
        TTT game = new TTT();
        HumanPlayer p1 = new HumanPlayer(1);
        HumanPlayer p2 = new HumanPlayer(-1);

        System.out.println("Welcome to Tic-Tac-Toe!");
        //game.turn = p1.turn();
        
        while (true) {
            System.out.println("Current board:");
            System.out.println(game); // print the current board
            System.out.println("Players turn: " + (game.turn == 1 ? "X" : "O"));
            System.out.println("Please enter your move (1-9): ");
            System.out.print("> ");

            if (game.turn == 1) 
                game.makeMove(p1.chooseMove(game)); 
            else
                game.makeMove(p2.chooseMove(game)); 

            // Check for win or draw
            if (game.threeInARow() != 0) {
                System.out.println("Player " + (game.threeInARow() == 1 ? "X" : "O") + " wins!");
                System.out.println(game);
                break;
            }     
            else if (game.isGameOver()) {
            System.out.println("It's a draw!");
            System.out.println(game);
            break;
            } 
        } 
       
    }
}