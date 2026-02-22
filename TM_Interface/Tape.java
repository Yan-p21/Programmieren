import java.util.*;

public class Tape {
    List<Character> band = new ArrayList<>();
    char pre;
    int head;
   

    Tape(char pre, int head, String init){
        this.pre = pre;
        this.head = head;
        
        char[] charArray = init.toCharArray();
        for(char c : charArray){
            this.band.add(c);
        }
    }

    char read(){
       return band.get(head); 
    }

    void write(char c){
        //band.remove(head); // alternativ band.set(head, c);
        band.set(head, Character.valueOf(c)); ///
        
    }

    void move(Move m){
        switch (m) {
            case LEFT:
                //this.head--;
                if (--this.head < 0){
                    this.band.addFirst(Character.valueOf(pre));
                    this.head = 0;
                }
                break;

            case RIGHT:
                this.head++;
                if (this.head >= this.band.size()){
                    this.band.addLast(Character.valueOf(pre));
                }
                break;
        }

    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        // convert List<Character> to String
        for (int i = 0; i < band.size(); i++) {
            if (i == head) {
                sb.append("{" + band.get(i) + "}");
            }
            else if (i == head - 1) {
                sb.append(band.get(i));
            }
            else {
                sb.append(band.get(i) + " ");
            }
        }
        return sb.toString();
    }

    public String bandToString(){
        StringBuilder sb = new StringBuilder();
        for (Character c : band) {
            sb.append(c);
        }
        return sb.toString();
    }
}

