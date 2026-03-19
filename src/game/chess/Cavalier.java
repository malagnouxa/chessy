package game.chess;

import game.Piece;
import game.Plateau;
import game.Position;

public class Cavalier extends Piece {

    public Cavalier(boolean estNoir) {
        super(estNoir, "Cavalier");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {

        // distance absolue parcourue en X et en Y
        int dx = Math.abs(end.x - start.x);
        int dy = Math.abs(end.y - start.y);

        // mouvement en "L" valide si (dx=2 et dy=1) ou (dx=1 et dy=2)
        if ((dx==2 && dy == 1) || (dx==1 && dy == 2)) {
            return true;    // le mouvement est correct
        }
        return false;
    }
}