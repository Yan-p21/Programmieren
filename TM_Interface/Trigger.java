public record Trigger(String fromState, char read){
    public String toString(){
        return fromState + "  " + read;
    }
}
