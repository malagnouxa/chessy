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
        return false;
    }
}