public class TTT{
    // Aufgabe 1
    int[] board = new int[9];
    int turn = 1;

    //Aufgabe 9
    Move[] history = new Move[9];
    int moves = 0;


    // Aufgabe 2
    boolean makeMove(int pos){
        assert pos >= 0;
        assert pos <= 8;

        if (board[pos] != 0) //Alternativ if (!(board[pos] == 0))
            return false;

        board[pos] = turn;

        //Aufgabe 9
        history[moves] = new Move(pos, turn);
        moves++;

        turn = - turn;
        return true;

    }

    // Aufgabe 3
    public String toString(){
        return board2String(new char[]{'O','.','X'});
    }

    
    // Aufgabe 4
    int threeInARow(){
        int[][] winning = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for(int[] row: winning){
            int winner = board[row[0]] + board[row[1]] +board[row[2]];
            if(winner == -turn * 3)
            return winner/3;
        }
        return 0;
    }
    
    // Aufgabe 5
    boolean isGameOver(){
        if(threeInARow() != 0)
            return true; // es gibt einen Gewinner

        for (int field : board) {
            if (field == 0) 
                return false; // es gibt noch freie Felder
        }
        return true;
    }
    
    // Aufgabe 6
    boolean makeMove(int... positions){
        for(int pos: positions){
            if(!makeMove(pos))
            return false;
        }
        return true;
    }
   
    // Aufgabe 7
    boolean isValid() {
        if (board.length != 9) return false;
        for(int i = 0; i < 9; i++) {
            if (board[i] == -1 || board[i] == 0 || board[i] == +1) continue;
            return false;
        }
        return true;
    }
    
    // Aufgabe 8
    String board2String(char[] symbol) {
        return board2String(board, symbol);
    }

    String board2String(int[] board, char[] symbol) {
        assert symbol.length == 3;
        assert isValid();
        String s = "";
        for(int i = 0; i < 9; i++) {
            s += symbol[board[i] + 1] + "  ";
            if (i % 3 == 2) s += "\n";
        }
        return s;
    }

    //Aufgabe 9
    String showHistory(){
        String res = "";
        int[] tempBoard = new int[9];
        for(Move m : history){
            if(m != null){   
                res = res + m + "\n";
                tempBoard[m.pos()] = m.turn();
                res = res + board2String(tempBoard, new char[]{'O','.','X'}) + "\n";
            }
        }
        res  = res + "\n";
        return res;
    }

    // getter for HumanPlayer
    public int get (int pos){
        return board[pos];
    }

    // Methode zum Rückgängigmachen des letzten Zuges
    public void undoMove(){
        if(moves == 0) return;

        Move lastMove = history[moves - 1];
        board[lastMove.pos()] = 0;
        turn = lastMove.turn();
        history[moves - 1] = null;
        moves--;
    }
}


