public record Action(char write, Move move, String toState){
    public String toString(){
        return write + "  " + move + "  " + toState;
    }
}

