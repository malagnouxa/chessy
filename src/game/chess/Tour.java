package game.chess;

import game.InvalidMoveException;
import game.Piece;
import game.Plateau;
import game.Position;

public class Tour extends Piece {

    public boolean firstMove = true; // pour vérif roque, à voir plus tard

    public Tour(boolean estNoir) {
        super(estNoir, "Tour");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board){

        int dx = Math.abs(end.x - start.x);
        int dy = Math.abs(end.y - start.y);

        if (dx != 0 && dy != 0 || dx == 0 && dy == 0) { // vérifie qu'elle se déplace bien sur une ligne ou colonne
          return false;
        }

        int sensX = Integer.signum(end.x - start.x); // sens de déplacement (vers droit/gauche)
        int sensY = Integer.signum(end.y - start.y); // sens de déplacement (vers haut/bas)

        int max = Math.max(dx, dy);

        for (int i = 1; i < max; i++){ // parcour chaque case de la case de départ + 1 à la case d'arrivé - 1

          int x = start.x + (i * sensX);
          int y = start.y + (i * sensY);

          Position nowPos = new Position(x, y);

          try{
            if (board.getPiece(nowPos) != null) { // vérifie que chaque case qu'elle est vide
              return false;
              }
          }
          catch (InvalidMoveException e){ // en cas d'erreur de math ou de calcul, s'assure que ça plante pas si jamais on sort du plateau
            return false; 
          }
        }

        return true;


    }
}