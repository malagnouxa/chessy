package game.chess;

import game.Plateau;
import game.Position;
import game.Piece;

public class Echiquier extends Plateau {

    public Echiquier() {
        super(8, 8);
    }

    @Override
    public void conditionsInitiales() {
        for (int i=0 ; i<8 ; i++) {
            ajoute(new Pion(false),new Position(i,1)); // pion blanc
            ajoute(new Pion(true), new Position(i,6)); // pion noir
        }
        // pieces blanches
        ajoute(new Tour(false), new Position(0,0));
        ajoute(new Tour(false), new Position(7,0));
        ajoute(new Cavalier(false), new Position(1,0));
        ajoute(new Cavalier(false), new Position(6,0));
        ajoute(new Fou(false), new Position(2,0));
        ajoute(new Fou(false), new Position(5,0));
        ajoute(new Roi(false), new Position(4,0));
        ajoute(new Reine(false), new Position(3,0));
        // pieces noires
        ajoute(new Tour(true), new Position(0,7));
        ajoute(new Tour(true), new Position(7,7));
        ajoute(new Cavalier(true), new Position(1,7));
        ajoute(new Cavalier(true), new Position(6,7));
        ajoute(new Fou(true), new Position(2,7));
        ajoute(new Fou(true), new Position(5,7));
        ajoute(new Roi(true), new Position(4,7));
        ajoute(new Reine(true), new Position(3,7));
    }

    @Override
    public String toString() {
        String res = "   A   B   C   D   E   F   G   H\n";
        for (int y=hauteur-1 ; y>=0 ; y--){
            res += y+1 + " "; // les numeros des lignes a gauche de l'echiquier

            for (int x=0 ; x<largeur ; x++){
                Piece p = plateau[x][y];
                if (p == null){
                    res += " .  ";
                } else{
                    res += " " + p.toString() + " ";
                }
            }
            res += "\n";
        }
        return res;
    }
}
