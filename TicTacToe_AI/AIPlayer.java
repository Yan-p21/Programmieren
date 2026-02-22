public class AIPlayer implements Players {
    public int symbol;

    AIPlayer(int symbol) {
        assert symbol == 1 || symbol == -1 : "Symbol must be +1 or -1";
        this.symbol = symbol;
    }

    public int turn() {
        return this.symbol; 
    }

    public int chooseMove(TTT game) {
       char[] board = convertBoard(game);
       return findBestMove(board);
    }

    private char[] convertBoard(TTT game) {
        char[] board = new char[9];
        for (int i = 0; i < 9; i++) {
            if (game.get(i) == 1) board[i] = 'X';
            else if (game.get(i) == -1) board[i] = 'O';
            else board[i] = AI.EMPTY;
        }
        return board;
    }
    
    private int findBestMove(char[] board) {
        int bestVal = Integer.MIN_VALUE;
        int bestMove = -1;
        char aiSymbol = (this.symbol == 1) ? 'X' : 'O';
        char humanSymbol = (this.symbol == 1) ? 'O' : 'X';
        
        for (int i = 0; i < 9; i++) {
            if (board[i] == AI.EMPTY) {
                board[i] = aiSymbol; // Simulate AI move
                int moveVal = AI.minimax(board, 0, false, Integer.MIN_VALUE, Integer.MAX_VALUE, aiSymbol, humanSymbol);
                board[i] = AI.EMPTY; // Undo move

                if (moveVal > bestVal) {
                    bestMove = i;
                    bestVal = moveVal;
                }
            }
        }
        return bestMove;
    }
}
