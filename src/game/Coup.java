package game;

public class Coup {
    // on met tout en final pcq un coup joué dans le passé ne peut être modifié
    public final Position depart;
    public final Position arrivee;
    public final Piece pieceDeplacee;
    public final Piece pieceCapturee;

    // constructeur
    public Coup(Position depart, Position arrivee, Piece pieceDeplacee, Piece pieceCapturee){
        this.depart = depart;
        this.arrivee = arrivee;
        this.pieceDeplacee = pieceDeplacee;
        this.pieceCapturee = pieceCapturee;
    }

    @Override
    public String toString() {
        String res = pieceDeplacee.getNom() + " : " + depart.toString()+ " -> " + arrivee.toString();
        if (pieceCapturee != null) {
            res += " (Mange " + pieceCapturee.getNom() + ")";
        }
        return res;
    }
}
