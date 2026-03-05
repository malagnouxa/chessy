package game.chess;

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
        return false;
    }
}