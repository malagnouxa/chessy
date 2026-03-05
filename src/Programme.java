import game.Position;
import game.Piece;
import game.Plateau;
import game.chess.Echiquier;
import game.chess.Pion;
import game.chess.Tour;

public class Programme {
    public static void main(String[] args) throws Exception {
        System.out.println("--- VÉRIFICATION DU SQUELETTE ---");

        // test de Position
        Position pos = new Position("E4");
        System.out.println("Position créée : " + pos.toString() + " (x=" + pos.x + ", y=" + pos.y + ")");

        // test Plateau (Héritage)
        Plateau plateau = new Echiquier();
        System.out.println("Échiquier instancié");

        // test toString
        Piece pionNoir = new Pion(true);
        Piece tourBlanche = new Tour(false);

        System.out.println("Pion Noir (toString) : " + pionNoir.toString()); // normalement,  "Pi"
        System.out.println("Tour Blanche (toString) : " + tourBlanche.toString()); // normalament, "to"

        // test de méthode abstraite (ne doit pas ccrash et juste renvoyer false)
        boolean testMove = pionNoir.isValidMove(new Position("E7"), new Position("E5"), false, plateau);
        System.out.println("Test isValidMove() vide : " + testMove);
    }
}