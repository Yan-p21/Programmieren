public class AI {

    static final char EMPTY = 0; // Empty cell

    // Winning combinations
    static int[][] wins = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
        {0, 4, 8}, {2, 4, 6}             // Diagonals
    };

    /**
     * Minimax algorithm with Alpha-Beta Pruning
     * @param board The current board state
     * @param depth The current depth of the recursion
     * @param isMax True if it's the maximizing player's turn, false otherwise
     * @param alpha The best value that the maximizer can guarantee
     * @param beta The best value that the minimizer can guarantee
     * @param aiSymbol The symbol used by the AI ('X' or 'O')
     * @param humanSymbol The symbol used by the human player ('X' or 'O')
     * @return The score of the board
     */
    public static int minimax(char[] board, int depth, boolean isMax, int alpha, int beta, char aiSymbol, char humanSymbol) {
        int score = evaluate(board, aiSymbol, humanSymbol);

        // Terminal states
        if (score == 10 || score == -10) {
            return score - depth; // Subtract depth to prefer faster wins or slower losses
        }
        if (!isMovesLeft(board)) {
            return 0; // Draw
        }

        if (isMax) { // Maximizing player (AI)
            int best = Integer.MIN_VALUE;

            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = aiSymbol; // AI plays
                    best = Math.max(best, minimax(board, depth + 1, false, alpha, beta, aiSymbol, humanSymbol));
                    board[i] = EMPTY;
                    alpha = Math.max(alpha, best);

                    if (beta <= alpha) break; // Beta cutoff
                }
            }
            return best;
        } else { // Minimizing player (Human)
            int best = Integer.MAX_VALUE;

            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = humanSymbol; // Human plays
                    best = Math.min(best, minimax(board, depth + 1, true, alpha, beta, aiSymbol, humanSymbol));
                    board[i] = EMPTY;
                    beta = Math.min(beta, best);

                    if (beta <= alpha) break; // Alpha cutoff
                }
            }
            return best;
        }
    }

    /**
     * Checks if there are any moves left on the board
     * @param board The current board state
     * @return True if there are empty cells, false otherwise
     */
    public static boolean isMovesLeft(char[] board) {
        for (char cell : board) {
            if (cell == EMPTY) return true;
        }
        return false;
    }

    /**
     * Evaluates the board and returns a score based on the current state
     * @param board The current board state
     * @param aiSymbol The symbol used by the AI ('X' or 'O')
     * @param humanSymbol The symbol used by the human player ('X' or 'O')
     * @return 10 if AI wins, -10 if Human wins, 0 otherwise
     */
    public static int evaluate(char[] board, char aiSymbol, char humanSymbol) {
        for (int[] win : wins) {
            if (board[win[0]] == board[win[1]] && board[win[1]] == board[win[2]]) {
                if (board[win[0]] == aiSymbol) return 10; // AI wins
                if (board[win[0]] == humanSymbol) return -10; // Human wins
            }
        }
        return 0; // No winner
    }
}
