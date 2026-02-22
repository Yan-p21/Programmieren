import java.util.Scanner;

public class TMCommandLine {

    public static void main(String[] args) {
        Itm tm = TM.init('S', 6, "S010101S", "S");

        tm.addTransition("S", '1', '1', Move.LEFT, "S");
        tm.addTransition("S", 'S', 'S', Move.RIGHT, "HALT");
        tm.addTransition("S", '0', '0', Move.LEFT, "0");
        tm.addTransition("0", '0', '0', Move.LEFT, "0");
        tm.addTransition("0", '1', '0', Move.RIGHT, "1");
        tm.addTransition("0", 'S', 'S', Move.RIGHT, "HALT");
        tm.addTransition("1", '0', '0', Move.RIGHT, "1");
        tm.addTransition("1", '1', '1', Move.LEFT, "D");
        tm.addTransition("1", 'S', 'S', Move.LEFT, "D");
        tm.addTransition("D", '0', '1', Move.LEFT, "S");
        
        System.out.println("Welcome to the Turing Machine Simulator!");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter 's' for step, 't' for tape and 'q' to quit.");
        System.out.println("Initial Tape: " + tm.getTape() + " -- " + tm.getStatus());
        System.out.print("> ");
        
        char input = scanner.next().charAt(0);

        while ((input != 'q') && (!tm.getStatus().equals("HALT"))) {
            System.out.print("  ");

            if (input == 's') {
                tm = tm.step();
                System.out.println(tm.getTape() + " -- " + tm.getStatus());
                System.out.print("> ");
            }
            else if (input == 't') {
                System.out.println(tm.getTape());
                System.out.print("> ");
            }
            else if (input == 'q') {
                System.out.println("Quitting...");
            }
            else {
                System.out.println("Invalid input. Please try again.");
                System.out.print("> ");
            }
            
            input = scanner.next().charAt(0);

        }

        scanner.close();
    }
}