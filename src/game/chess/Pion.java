package game.chess;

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
        return false;
    }
}
