package game.chess;

import game.Piece;
import game.Plateau;
import game.Position;

public class Fou extends Piece {

    public Fou(boolean estNoir) {
        super(estNoir, "Fou");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {
        return false;
    }
}