package game.chess;

import game.Piece;
import game.Plateau;
import game.Position;

public class Roi extends Piece {

    public boolean firstMove = true; // vérif pour roque, à voir plus tard

    public Roi(boolean estNoir) {
        super(estNoir, "Roi");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {
        
      int dx = Math.abs(end.x - start.x);
      int dy = Math.abs(end.y - start.y);

      if (dx > 1 || dy > 1 || (dx == 0 && dy == 0)) { // vérifie que le roi ne déplace pas de plus d'une case
        return false;
      }

      return true;
    }
}