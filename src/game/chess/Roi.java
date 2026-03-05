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
        return false;
    }
}