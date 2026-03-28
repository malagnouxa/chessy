package game.chess;

import game.InvalidMoveException;
import game.Piece;
import game.Plateau;
import game.Position;

public class Pion extends Piece {
    public boolean firstMove = true;

    public Pion(boolean estNoir) {
        super(estNoir, "Pion");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {

        int dir;
        if (this.estNoir()) { // définit la direction du poin, si noir il descend (-1) si blanc il monte (1)
          dir = -1;
        }
        else {
          dir = 1;
        }

        int dx = Math.abs(end.x - start.x);
        int dy = (end.y - start.y); // on a besoin de savoir si dy est + ou -

        if (dx == 0 && dy == dir && !isCapture) { // le pion avance tout droit sur une case vide (isCapture == false)
          return true;
        }

        if (dx == 1 && dy == dir && isCapture) { // le pion avance en diagonale pour manger (isCapture == true)
          return true;
        }

        if (dx == 0 && dy == 2*dir && !isCapture && firstMove) { // le pion avance de 2 cases lors de son premier coup

          Position nowPos = new Position(end.x, end.y - dir); // sélectionne la case qui est survolé

          try{
            if (board.getPiece(nowPos) != null) { // vérifie pour chaque case qu'elle est vide
              return false;
              }
          }
          catch (InvalidMoveException e){ // en cas d'erreur de math ou de calcul, s'assure que ça plante pas si jamais on sort du plateau
            return false; 
          }

          return true;
        }

        return false;
        }
    }
