public interface Players {
    
    int turn(); // return the symbol of the player (+1 or -1)

    int chooseMove(TTT game); // return the position (0..8) of the next move
} 
