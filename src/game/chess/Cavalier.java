package game.chess;

import game.InvalidMoveException;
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

        if (!((dx == 2 && dy == 1) || (dx ==1 && dy == 2))){
            return false;
        }

        try{
            Piece pieceArrivee = board.getPiece(end);

            if((pieceArrivee != null) && (pieceArrivee.estNoir() == this.estNoir())){
                return false;
            }
        } catch (InvalidMoveException e){
            return false; // si l'arrivee est hors plateau
        }
        return true;
    }
}