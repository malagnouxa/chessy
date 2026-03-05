package game.chess;

import game.Piece;
import game.Plateau;
import game.Position;

public class Reine extends Piece {

    public Reine(boolean estNoir) {
        super(estNoir, "Reine");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {
        return false;
    }
}