import java.util.*;

public class Table {
    Map<Trigger, Action> map;

    Table(){
        this.map = new HashMap<>();
    }

    void add(String fromState, char read, char write, Move move, String toState){
       this.map.put(new Trigger(fromState, read), new Action(write, move, toState));
    }

    //Altenative 
    void addTA(Trigger t, Action a){
        this.map.put(t, a);
    }

    Action findAction(Trigger t){
        if(map.containsKey(t)){
            return map.get(t);
        }
        return null;
    }
}
