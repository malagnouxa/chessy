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

        int dx = Math.abs(end.x - start.x);
        int dy = Math.abs(end.y - start.y);

        return (dx == 2 && dy == 1) || (dx ==1 && dy == 2);
    } // j'ai retiré l'entièreté du try catch car je check déjà que getpiece(end) soit dans le plateau et que la pièce d'arriver appartienne pas au mec
}