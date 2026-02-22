public class TM implements Itm {
    Tape tape;
    Table table = new Table();
    String fromState;

    TM(char pre, int head, String init, String state){
        this.tape = new Tape(pre, head, init);
        this.fromState = state;
    }

    public TM step() {
        Action resAction = table.findAction(new Trigger(fromState, tape.read())); // fromState and read
        if (resAction == null) {
            this.fromState = "HALT"; // Stop the machine if no action is found
            System.out.println("No action found for state: " + fromState + " and read: " + tape.read());
            return this;
        }

        tape.write(resAction.write()); // write 
        tape.move(resAction.move());   // move
        this.fromState = resAction.toState();   // toState
        
        return this;
    }

    public void addTransition(String fromState, char read, char write, Move move, String toState) {
        table.add(fromState, read, write, move, toState);
    }

    public String getTape() {
        //return tape.bandToString(); // for TMApp output
        return tape.toString(); // for better visualization (with head position)
    }

    public String getStatus() {
        return this.fromState;
    }

    public static TM init(char pre, int head, String init, String state){
        return new TM(pre, head, init, state);
    }
}
