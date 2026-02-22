import lvp.Clerk;
import lvp.skills.Text;
import lvp.skills.Interaction;
import lvp.views.Dot;
import lvp.views.Turtle;

public class gameGrafik {

    static TTT game = new TTT();
    static HumanPlayer p1 = new HumanPlayer(1);
    static HumanPlayer p2 = new HumanPlayer(-1);
    static Turtle turtle = new Turtle();
    static double cellSize = 50;
    
   public static void main(String[] args) {
        Clerk.clear();
        
        
        Clerk.markdown("# Wilkommen zu Tic-Tac-Toe!!");
        Clerk.markdown("Klicke auf das Spielfeld um deinen Zug zu machen.");
        
        
        // Board zeichnen
        board(turtle, 50);        
        turtle.write();

        //Spiel starten
        playGame();  

    }

    static void square(Turtle t, double size) {
        for (int i = 0; i < 4; i++) {
            t.forward(size).left(90);
        }
    }

    static void board(Turtle t, double size) {
        for (int i = 0; i < 9; i++) {
            square(t, size);
            t.forward(size);
            if ((i + 1) % 3 == 0) {
                t.backward(size * 3).left(90).forward(size).right(90);
            }
        }
    }


    static void playGame() {
        while (true) {
            // Aktuellen Spielstand anzeigen
            Clerk.markdown("### Aktuelles Spielfeld:");
            Clerk.markdown("```\n" + game + "\n```");

            // Überprüfen, ob das Spiel vorbei ist
            if (game.threeInARow() != 0) {
                Clerk.markdown("### Spieler " + (game.threeInARow() == 1 ? "X" : "O") + " gewinnt!");
                break;
            } else if (game.isGameOver()) {
                Clerk.markdown("### Unentschieden!");
                break;
            }
            
            // Spielerzug
            Clerk.markdown("### Spieler " + (game.turn == 1 ? "X" : "O") + ", Du bist am Zug!");
            int move = getPlayerMove();

            if (game.makeMove(move)) {
               updateBoard(turtle, move, game.turn == 1 ? "X" : "O");
            } else {
                Clerk.markdown("Ungültiger Zug! Bitte versuche es erneut.");
            }

        }
    }

    static int getPlayerMove() {
        while (true) {
            Dot click = 
            int col = (int)(click.x / cellSize); // Spalte berechnen
            int row = (int)(click.y / cellSize); // Zeile berechnen
            int pos = row * 3 + col; // Position im Spielbrett berechnen

            if (pos >= 0 && pos < 9) {
                return pos; // Rückgabe der gültigen berechneten Position
            } else {
                Clerk.markdown("Ungültiger Klick! Bitte klicke innerhalb des Spielfelds.");
            }
        }
    }

    static void updateBoard(Turtle t, int pos, String symbol) {
        int row = pos / 3;
        int col = pos % 3;

        // Mittelpunkt der Zelle berechnen
        double x = col * cellSize + cellSize / 2;
        double y = row * cellSize + cellSize / 2;

        // Symbol in der Mitte der Zelle zeichnen
        t.setPosition(x, y);
        t.write(String.valueOf(symbol));
    }
}

